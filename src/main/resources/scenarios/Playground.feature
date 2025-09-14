@Playground
Feature: Playground - Testing grounds scenario steps

  Scenario: Example - Scenario that we want to test
  Given API -Self Reg
    Given API - SonarQube : Get Metrics Measure - Example

  Scenario: DB Test Script Check Card in Table
    Given DB Test Script: Check Card "<card>" Exists in database

  Scenario: DB Test Script Remove Card From Table
    Then DB Test Script: Remove card "<card>" from database