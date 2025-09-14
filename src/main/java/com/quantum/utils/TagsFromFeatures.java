package com.quantum.utils;

import com.google.common.base.Joiner;
import com.quantum.steps.Logger;
import junit.framework.Assert;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TagsFromFeatures {

    static List<String> excludedFolders = Arrays.asList(new String[]{"mobile", "CommonComponents"});
    static String strRegex = "[^@]*[^\\s,]$";

    public static void main(String[] args) {
        List<Path> featureFiles = getExcludedFolders(getPathsForFeature(), excludedFolders);
        List<String> myTagLines = new ArrayList<>();
        featureFiles.forEach(featurePath -> {
            try {
                List<String> tagLines = Files.readAllLines(
                                Paths.get(featurePath.toString()))
                        .stream()
                        .filter(line -> line.contains("@") && !line.contains(".com") && (line != " " || !line.equals(null)))
                        .collect(Collectors.toList());

                for (String strTag : tagLines) {
                    List<String> tags = Arrays.asList(strTag.split("@"));
                    for (String splitTag : tags) {
                        if (!splitTag.equals("") || !splitTag.equals(null) || !splitTag.equals(" ")) {
                            myTagLines.add(splitTag.replaceAll("[,\\s]", ""));
                        }
                    }
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        List<String> sortedUniqueTags = myTagLines
                .stream()
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        sortedUniqueTags.forEach(System.out::println);
    }

    /**
     * Prints info to standard output
     * @feature tag 1, @feature tag2,.. : childtag1, childtag2,...childtagN. (per file)
     */
    public static void printChildTagsFromFeatureFile() {
        List<Path> featureFiles = getExcludedFolders(getPathsForFeature(), excludedFolders);
        HashMap<String, List<String>> featureTagsDictionary = new HashMap<String, List<String>>();
        featureFiles.forEach(featurePath -> {
            try {
                List<String> tagLines = Files.readAllLines(
                        Paths.get(featurePath.toString()))
                        .stream()
                        .filter(line -> line.contains("@") && !line.contains(".com") && (line != " " || !line.equals(null)))
                        .collect(Collectors.toList());
                if (tagLines.size() > 0) {
                    String mainTag = tagLines.get(0);
                    List<String> listTagsNewList = new ArrayList<String>();
                    //loop over tagged lines but skip master/first line
                    for (String strTag : tagLines.stream().collect(Collectors.toList()).subList(1,tagLines.size())) {
                        List<String> tags = Arrays.asList(strTag.split("\\s"));
                        for (String splitTag : tags) {
                            if (!splitTag.equals("")){
                                listTagsNewList.add(splitTag.replaceAll("[@]", ""));
                            }
                        }
                        featureTagsDictionary.put(mainTag, listTagsNewList);
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        //output @feature tags, @feature tag1,.. : childtag1, childtag2, etc.
        for (String key : featureTagsDictionary.keySet()) {
            System.out.print(key +": ");
            List<String> list = featureTagsDictionary.get(key);
            for (String item : list) {
                System.out.print(" " + item + ",");
            }
            System.out.println(""); //output new line
        }
    }

    private static List<Path> getPathsForFeature() {
        List<Path> result = null;
        try (Stream<Path> walk = Files.walk(Paths.get(getResourcesPath()))) {
            result = walk
                    .filter(Files::isRegularFile)   // is a file
                    .filter(p -> p.getFileName().toString().endsWith(".feature"))
                    .collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return result;
    }

    private static List<Path> getExcludedFolders(List<Path> pathList, List<String> excludedStrList) {

        List<Path> goodFolders = new ArrayList<>();
        for (Path myFolder : pathList) {
            Boolean isExcluded = false;
            for (String excludedFolder : excludedStrList) {
                if (myFolder.toString().contains(excludedFolder)) {
                    isExcluded = true;
                }
            }
            if (!isExcluded) {
                goodFolders.add(myFolder);
            }
        }
        goodFolders.stream()
                .forEach(System.out::println);
        return goodFolders;
    }

    private static String getResourcesPath() {
        final String modulePath = System.getProperty("user.dir");
        return Joiner.on(File.separator)
                .join(modulePath, "src", "main", "resources", "scenarios");
    }
}
