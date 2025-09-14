package com.quantum.utils;

import com.google.common.base.Joiner;
import com.quantum.steps.Logger;
import junit.framework.Assert;
import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class ParentTagsFromAlmFailedTags {
    static final String modulePath = System.getProperty("user.dir");
    static final String FilePaths = Joiner.on(File.separator)
            .join(modulePath,"src", "main", "resources", "scenarios", "olbRefresh", "regression");
    static final String failedTestFilePath = Joiner.on(File.separator)
            .join(modulePath, "src", "main", "resources", "scenarios", "misc","failedTestCases.txt");

    public static void main(String[] args) throws Exception {
        getAllParentTagsBasedonFile();
    }

    /**
     *
     * @return For all lines/tags in failedTestFilePath, return concatenated string of parent tags.
     * @throws Exception
     */
    public static String getAllParentTagsBasedonFile() throws Exception {
        String tagString = "";
        try {
            BufferedReader br = new BufferedReader(new FileReader(new File(failedTestFilePath)));
            String line = "";
            br.readLine(); //skip first line header
            while ((line = br.readLine()) != null && !line.equals("")) {
                tagString += line + ",";
            }
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        String allParentTags = "";
        String[] tags = tagString.split(",");
        for (String tag : tags) {
            List<File> fileList = new ArrayList<File>();
            fileList.add(new File(FilePaths));
            String parentTag = scanAllFeatureFilesAndReturnParentTags(fileList, tag);
            if (allParentTags.contains(parentTag)){
                Logger.logWarning(String.format("Parent tag %s exists already for child tag %s", parentTag, tag));
            }
            allParentTags += parentTag + ",";
        }
        List<String> listParentTags = removeDuplicates(allParentTags);
        Logger.logComment("allParentTags: " + listParentTags.toString().replace("@","").replace(" ",""));

        return listParentTags.toString().replace("@","").replace(" ","");
    }

    /**
     * @param s String to be scanned for duplicates; comma separated.
     * @return List of Strings that are not duplicates of one another.
     */
    private static List<String> removeDuplicates(String s) {
        Assert.assertNotNull("Remove Duplicates: String is null", s);
        String[] brokenList = s.split(",");
        List<String> list = new ArrayList<>();
        list.addAll(Arrays.stream(brokenList).distinct().collect(Collectors.toList()));
        return list;
    }

    /**
     * Recursively scans fileList and if file is directory call itself on and directory until
     * a File type is found, then get for File, return the parent tag(s)
     * @param fileList List of Files/Directories at one given directory level
     * @param childTag if a match is found, get Parent tag from file
     * @return
     * @throws Exception
     */
    private static String scanAllFeatureFilesAndReturnParentTags(List<File> fileList, String childTag) throws Exception {
        List<File> fileChildren = null;
        List<File> fileOther = new ArrayList<>(); //variable to capture all other files not including File at index 0
        if (fileList == null) {
            return "";
        }
        if (fileList.size() > 1) fileOther = fileList.subList(1, fileList.size());
        if (fileList.get(0).isDirectory()) {
            // File fileList at index 0 is a directory, get all children files.
            fileChildren = Arrays.stream(fileList.get(0).listFiles())
                    .collect(Collectors.toList());
            if (fileList.size() > 1) {
                return scanAllFeatureFilesAndReturnParentTags(fileChildren, childTag) +
                        scanAllFeatureFilesAndReturnParentTags(fileOther, childTag);
            } else {
                return scanAllFeatureFilesAndReturnParentTags(fileChildren, childTag);
            }
        } else {
            //file is not a directory and is a file
            BufferedReader br = new BufferedReader(new FileReader(fileList.get(0)));

            String line = br.readLine(); //line 1
            String regex = "^(@[a-zA-Z0-9-]+)[\\s\\S]*$";
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(line);
            String parentTag = "";
            if (matcher.matches()) {
                parentTag = matcher.group(1);
                while ((line = br.readLine()) != null) {
                    if (line.contains(childTag)) {
                        Logger.logComment(String.format("Found child tag %s", childTag));
                        return parentTag;
                    }
                }
            }
            if (fileList.size() > 1) {
                return scanAllFeatureFilesAndReturnParentTags(fileOther, childTag);
            }
        }
        return "";
    }
}
