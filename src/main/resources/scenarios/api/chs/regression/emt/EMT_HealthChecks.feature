@HealthCheck-EMT-CHS-API
Feature: CHS API - Health Checks for EMT Channel Services

  Scenario: 'Get Profile API'
    Given CHS - EMT: Health Check 'Get Profile'
    
  Scenario: 'Recipient APIs - List / Add / Update / Delete'
    Given CHS - EMT: Health Check 'Recipients - List / Add / Update / Delete'

  Scenario: 'AutoDeposit APIs - List / Add / Update / Delete'
    Given CHS - EMT: Health Check 'AutoDeposit - List / Add / Update / Delete'

  Scenario: 'Money Transfer APIs - Send / List / Cancel'
    Given CHS - EMT: Health Check 'Money Transfer - Send / List / Cancel'

  Scenario: 'Money Request APIs - Send / List / Cancel'
    Given CHS - EMT: Health Check 'Money Request - Send / List / Cancel'