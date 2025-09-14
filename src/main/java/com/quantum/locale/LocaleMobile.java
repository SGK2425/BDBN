package com.quantum.locale;

public class LocaleMobile extends LocaleBase {

    /**
     * Login class holding all the login related information
     */
    public static class Login {

        //All labels/other textual info required for current class should be declared and defined in static block
        public static String signIn, signInButtonText, securityQuestionLabel, welcomeTitle, incognitoTab, securelyLoading,
                trustThisDevice, continueButtonText, gotItButtonText, otpNextButton, otpRadioButtonSMS, otpSendCodeButton,
                otpConfirmButton, popUpAllow, experienceDialogClose;

        static {
            if (isEnglish()) {
                signIn = "SignIn";
                signInButtonText = "SIGN IN";
                securityQuestionLabel = "Your Answer";
                welcomeTitle = "Welcome";
                incognitoTab = "New Incognito tab";
                securelyLoading = "Securely loading";
                trustThisDevice = "Trust this device";
                continueButtonText = "CONTINUE";
                gotItButtonText = "Got it";
                otpNextButton = "NEXT";
                otpSendCodeButton = "SEND CODE";
                otpRadioButtonSMS = "SMS text";
                otpConfirmButton = "CONFIRM";
                popUpAllow = "Allow";
                experienceDialogClose = "Cancel";
            } else if (isFrench()) {
                signIn = "Ouverture de session";
                signInButtonText = "Ouverture de session";
                securityQuestionLabel = "Votre Réponse";
                welcomeTitle = "Bienvenue!";
                incognitoTab =  "Nouv. onglet nav. privée";
                securelyLoading = "Chargement sécurisée";
                trustThisDevice = "Faites confiance à cet appareil";
                continueButtonText = "CONTINUER";
                gotItButtonText = "ai compris";
                otpNextButton = "SUIVANT";
                otpSendCodeButton = "ENVOYER LE CODE";
                otpRadioButtonSMS = "Message texte (SMS)";
                otpConfirmButton = "CONFIRMER";
                popUpAllow = "Autoriser";
                experienceDialogClose = "Annuler";
            }
        }
    }

    /**
     * eTransfer class which will be holding labels and/or other textual information related to eTransfer screen
     */
    public static class EMTLanding {

        //All labels/other textual info required for current class should be declared and defined in static block
        public static String eTransferOption, sendMoney, contactUs, requestMoney, manageAutoDeposit, viewHistory, recipients, manageContacts, receiveMoney, fulFillRequest, bridgeReceiveBtn, bridgeFulFillBtn;

        static {
            if (isEnglish()) {
                eTransferOption = "interac e-transfer";
                sendMoney = "Send money";
                requestMoney = "Request money";
                viewHistory = "View history";
                manageContacts = "Manage contacts";
                manageAutoDeposit = "Manage Autodeposit";
                recipients = "recipients";
                contactUs = "Contact us";
                receiveMoney = "Receive money";
                fulFillRequest = "Fulfill money";
                bridgeReceiveBtn = "DEPOSIT MONEY";
                bridgeFulFillBtn = "ACCEPT REQUEST";

            } else if (isFrench()) {
                eTransferOption = "virement interac";
                sendMoney = "Envoyer de l’argent";
                requestMoney = "Demander des fonds";
                viewHistory = "Consulter l’historique";
                manageAutoDeposit = "Gérer le Dépôt automatique";
                manageContacts = "Gérer les contacts";
                recipients = "Mes destinataires";
                contactUs = "Nous joindre";
                receiveMoney = "Receive money";
                fulFillRequest = "Fulfill money";
                bridgeReceiveBtn = "DÉPOSER DES FONDS";
                bridgeFulFillBtn = "ACCEPTER LA DEMANDE";
            }
        }
    }

    /**
     * Contacts class which will be holding labels and/or other textual information related to contacts screen
     */
    public static class Contacts {

        //All labels/other textual info required for current class should be declared and defined in static block
        public static String chooseYourContact, addContact, addNewContactButton, addNewContactButton1, manageYourContactsTitle, contactInfo, nameLabel, emailLabel, notificationLangTitle, addContactBtn,
        saveContactBtn, languageInformation, langInfo, langEnglish, langFrench, confirmationMessage, confirmationText, sendMoneyBtn, requestMoneyBtn, editFormBtn, editContactTitle, contactDetailTitle, editContactBtn, deleteContactBtn,
        errorEmptyNameText, errorEmptyEmailText;

        static {
            if (isEnglish()) {
                chooseYourContact = "Choose your contact";
                addContact = "Add a new contact";
                addNewContactButton = "ADD A NEW CONTACT";
                addNewContactButton1 = "add a new contact";
                manageYourContactsTitle = "Manage your contacts";
                contactInfo = "Contact information";
                nameLabel = "Name";
                emailLabel = "Email address";
                notificationLangTitle = "Notification language";
                addContactBtn = "Add Contact";
                languageInformation = "Choose the language you’d like INTERAC to use for the notifications they’ll send to your contact.";
                langInfo = "Choose the language";
                langEnglish = "English";
                langFrench = "French";
                confirmationMessage = "Success!";
                confirmationText = "You have added";
                sendMoneyBtn = "Send Money";
                requestMoneyBtn = "Request Money";
                editFormBtn = "EDIT";
                editContactTitle = "Edit a contact";
                saveContactBtn = "Save Contact";
                contactDetailTitle = "Contact details";
                editContactBtn = "Edit Contact";
                deleteContactBtn = "Delete Contact";
                errorEmptyNameText = "Error:\nOops, you’ll need to enter your contact’s name.";
                errorEmptyEmailText = "Error:\nYou’re missing an email address. Add it now?";

            } else if (isFrench()) {
                chooseYourContact = "Sélection du destinataire";
                addContact = "Ajout d’un destinataire";
                addNewContactButton = "AJOUT D'UN DESTINATAIRE";
                addNewContactButton1 = "ajout d’un destinataire";
                manageYourContactsTitle = "Manage your contacts";
                contactInfo = "Contact information";
                nameLabel = "Name";
                emailLabel = "Email address";
                notificationLangTitle = "Notification language";
                addContactBtn = "Add Contact";
                languageInformation = "Choose the language you’d like INTERAC to use for the notifications they’ll send to your contact.";
                langInfo = "Choose the language";
                langEnglish = "Anglais";
                langFrench = "Français";
                confirmationMessage = "Bravo!";
                confirmationText = "You have added";
                sendMoneyBtn = "Envoyer de L’argent";
                requestMoneyBtn = "Demander des Fonds";
                editFormBtn = "EDIT";
                editContactTitle = "Edit a contact";
                saveContactBtn = "Save Contact";
                contactDetailTitle = "Contact details";
                editContactBtn = "Edit Contact";
                deleteContactBtn = "Delete Contact";
                errorEmptyNameText = "Error:\nOops, you’ll need to enter your contact’s name.";
                errorEmptyEmailText = "Error:\nYou’re missing an email address. Add it now?";
            }
        }
    }

    /**
     * Send Money class which will be holding labels and/or other textual information related to send money screens
     */
    public static class SendMoney {

        //All labels/other textual info required for current class should be declared and defined in static block
        public static String amount, fromYourAccount, fromAccount, sendMoney, autoDepositMessage, securityQuestionLabel, enterYourQuestion, enterYourAnswer, reEnterYourAnswer,
                reviewAndConfirm, sendingToLabel, fromYourAccountLabel, messageLabel, eTransferHeaderDetails, sendMoneyAccountListTitle, enterMessage, confirmationMessage,
                confirmationScreenTitle, sendAnotherLabel, confirmationLabel, btnSendMoney, btnSendMoneyCaps, sendingMoneyToLabel, sendingMoneyToText, messageBoxFilledForm, yourEmail, youShouldKnowText, partialConfirmationText,
                btnAllDoneCaps;

        static {
            if (isEnglish()) {
                amount = "amount";
                fromYourAccount = "From your account";
                fromAccount = "from account";
                sendMoney = "Send money";
                autoDepositMessage = "registered for Autodeposit. You don’t need to set a security question";
                securityQuestionLabel = "Security question";
                enterYourQuestion = "Enter your question";
                enterYourAnswer = "Enter your answer";
                reEnterYourAnswer = "Re-enter your answer";
                reviewAndConfirm = "Review and confirm";
                sendingToLabel = "Sending to";
                fromYourAccountLabel = "From your account";
                messageLabel = "Message";
                eTransferHeaderDetails = "Your e-Transfer details";
                sendMoneyAccountListTitle = "Choose your from account";
                enterMessage = "Enter your message";
                confirmationMessage = "Success!";
                confirmationScreenTitle = "Success! You're all set.";
                sendAnotherLabel = "send another";
                confirmationLabel = "Confirmation #";
                btnSendMoney = "send money";
                btnSendMoneyCaps = "SEND MONEY";
                sendingMoneyToLabel = "sending money to";
                sendingMoneyToText = "You're sending money to:";
                messageBoxFilledForm = "Message (optional)";
                yourEmail = "email address";
                youShouldKnowText = "You should know: You can cancel this e-Transfer for free up to 11:59 p.m. EST on the same day it was sent. After that, a $5 cancellation fee may apply.";
                partialConfirmationText = "sent $";
                btnAllDoneCaps = "ALL DONE!";

            } else if (isFrench()) {
                amount = "Montant";
                fromYourAccount = "De mon compte";
                fromAccount = "De mon compte";
                sendMoney = "Envoyer";
                autoDepositMessage = "registered for Autodeposit. You don’t need to set a security question";
                securityQuestionLabel = "Question de sécurité";
                enterYourQuestion = "Entrer votre question";
                enterYourAnswer = "Entrer la réponse";
                reEnterYourAnswer = "Entrer la réponse à nouveau";
                reviewAndConfirm = "Vérifier et valider";
                sendingToLabel = "Renseignements du contact";
                fromYourAccountLabel = "De mon compte";
                messageLabel = "Message";
                eTransferHeaderDetails = "Vos renseignements";
                sendMoneyAccountListTitle = "De mon compte";
                enterMessage = "Entrez votre message";
                confirmationMessage = "Bravo!";
                confirmationScreenTitle = "C’est fait. Bravo!";
                sendAnotherLabel = "autre envoi";
                confirmationLabel = "Numéro de référence:";
                btnSendMoney = "envoyer";
                btnSendMoneyCaps = "ENVOYER";
                sendingMoneyToLabel = "Renseignements du contact";
                sendingMoneyToText = "Renseignements du contact";
                messageBoxFilledForm = "Message (facultatif)";
                yourEmail = "adresse courriel";
                youShouldKnowText = "You should know: You can cancel this e-Transfer for free up to 11:59 p.m. EST on the same day it was sent. After that, a $5 cancellation fee may apply.";
                partialConfirmationText = "sent $";
                btnAllDoneCaps = "TERMINÉ!";
            }
        }
    }

    /**
     * Auto deposit class which will be holding labels and/or other textual information related to auto deposit screens
     */
    public static class AutoDeposit {

        //All labels/other textual info required for current class should be declared and defined in static block
        public static String autoDepositPlusBtn, autoDepositRegisterNowButton, registerNowBtnCaps, pendingLabel, pendingLabel1, adRegistrationTextOne, adRegistrationTextTwo, manageAdListHelperText, wantToDeleteThisEmailLabel,
                confirmDeleteButtonLabel, confirmDeleteButtonLabelCaps , listAutoDepositLabel, adRegistrationHelperText, adRegistrationNoAccountError, adRegistrationNoEmailError, autoDepositEmailLabel, registerForAutoDepositTitle,
                autoDepositAccountLabel, registerLabel, registerBtnCaps, noteLabel, noteText_AD, helpTextPartial, confirmClose, confirmStay, manageAutoDeposit, errorIcon, emptyEmailError, incorrectEmailFormatError,
                emailErrorAlreadyRegistered, yourEmailAddress, done, emailSplitString, autoDepositAccountsLabel, almostDoneText, checkInboxText, youGetEmailText, gotItButtonText, gotItBtnCaps, confirmationAccountText, confirmationTextOnceYouVerify,
                deleteEmailBtnCaps, informationText, maxRegistrationsError;

        static {
            if (isEnglish()) {
                autoDepositPlusBtn = "Add a new registered email";
                autoDepositRegisterNowButton = "register now";
                registerNowBtnCaps = "REGISTER NOW";
                pendingLabel = "pending";
                pendingLabel1 = "Pending";
                adRegistrationTextOne = "Get your money faster";
                adRegistrationTextTwo = "Sign up to receive e-Transfers without the extra step. No questions. No passwords. Just an automatic deposit right into your account.";
                manageAdListHelperText = "Add or delete your registered emails. Money sent to your registered emails is deposited automatically. No password needed!";
                wantToDeleteThisEmailLabel = "Want to remove this email from Autodeposit?";
                confirmDeleteButtonLabel = "yes, delete";
                confirmDeleteButtonLabelCaps = "YES, DELETE";
                listAutoDepositLabel = "List of autodeposits";
                adRegistrationHelperText = "P.S. You’ll get an email from INTERAC after this to complete your registration. Make sure to use the link provided!";
                adRegistrationNoAccountError = "Error: Oops, you’ll need to select an account.";
                adRegistrationNoEmailError = "Error: Oops, you’re missing an email address.";
                autoDepositEmailLabel = "Your email address";
                registerForAutoDepositTitle = "Register for Autodeposit";
                autoDepositAccountLabel = "To your account";
                registerLabel = "register";
                registerBtnCaps = "REGISTER";
                noteLabel = "Note:";
                noteText_AD = "People will see the name you’ve registered with us.";
                helpTextPartial = "P.S.";
                confirmClose = "yes, exit";
                confirmStay = "no, stay";
                manageAutoDeposit = "Manage Autodeposit";
                emptyEmailError = "Oops, you’ll need to enter an email address.";
                errorIcon = "Error:";
                incorrectEmailFormatError = "Make sure your email is in the format example@bmo.com.";
                emailErrorAlreadyRegistered = "This email is already registered. Try another?";
                yourEmailAddress = "email address";
                done = "Done editing email address";
                emailSplitString = " address ";
                autoDepositAccountsLabel = "Choose your deposit account";
                almostDoneText = "Almost done!";
                checkInboxText = "Check your inbox.";
                youGetEmailText = "get an email from interac to verify your email address.";
                gotItButtonText = "got it!";
                gotItBtnCaps = "GOT IT!";
                confirmationAccountText = "will now be automatically deposited in";
                confirmationTextOnceYouVerify = "once you verify, all interac e-transfers to";
                deleteEmailBtnCaps = "DELETE EMAIL";
                informationText = "Let’s get you set up! Simply enter your email address and choose a deposit account and you’ll be on your way.";
                maxRegistrationsError = "You can only have 5 emails at one time registered for INTERAC e-Transfer Autodeposit.";
            } else if (isFrench()) {
                autoDepositPlusBtn = "KEY.EMT.AUTODEPOSIT.MANAGE.LIST.ADDEMAIL";
                autoDepositRegisterNowButton = "INSCRIVEZ-VOUS DÈS MAINTENANT";
                registerNowBtnCaps = "INSCRIVEZ-VOUS DÈS MAINTENANT";
                pendingLabel = "En Attente";
                pendingLabel1 = "En Attente";
                adRegistrationTextOne = "Obtenez votre argent plus rapidement";
                adRegistrationTextTwo = "Inscrivez-vous pour recevoir des virements INTERAC sans devoir suivre les étapes supplémentaires. Aucune question. Aucun mot de passe. Simplement un dépôt automatique effectué directement dans votre compte.";
                manageAdListHelperText = "Ajoutez ou supprimez vos adresses courriel inscrites. Les fonds envoyés à vos adresses courriel inscrites sont déposés automatiquement. Aucun mot de passe n’est nécessaire!";
                wantToDeleteThisEmailLabel = "Voulez-vous supprimer ce courriel du Dépôt automatique?";
                confirmDeleteButtonLabel = "oui, supprimer le courriel";
                confirmDeleteButtonLabelCaps = "OUI, SUPPROMER LE COURRIEL";
                listAutoDepositLabel = "KEY.EMT.AUTODEPOSIT.MANAGE.LIST.ITEMLIST";
                adRegistrationHelperText = "P.-S. Vous recevrez un courriel d’INTERAC par la suite pour terminer votre inscription. Assurez-vous d’utiliser le lien fourni.";
                adRegistrationNoAccountError = "Oups, vous devez sélectionner un compte.";
                adRegistrationNoEmailError = "Oups, vous avez oublié d’inscrire une adresse courriel.";
                autoDepositEmailLabel = "Votre adresse courriel";
                registerForAutoDepositTitle = "Inscrivez-vous au Dépôt automatique";
                autoDepositAccountLabel = "Dans votre compte";
                registerLabel = "inscription";
                registerBtnCaps = "INSCRIPTION";
                noteLabel = "Remarque: ";
                noteText_AD = "Les gens verront le nom avec lequel vous vous inscrivez.";
                helpTextPartial = "P.-S.";
                confirmClose = "oui, quitter";
                confirmStay = "non, rester";
                manageAutoDeposit = "Gérer le Dépôt automatique";
                emptyEmailError = "Oups! Il faudrait entrer une adresse courriel.";
                errorIcon = "Erreur:";
                incorrectEmailFormatError = "Votre adresse courriel doit suivre le format example@bmo.com.";
                emailErrorAlreadyRegistered = "Cette adresse courriel est déjà inscrite. Voulez-vous en essayer une autre?";
                yourEmailAddress = "adresse courriel";
                done = "KEY.EMT.AUTODEPOSIT.REGISTER.SELECTEMAIL.RIGHTBTN.ACC";
                emailSplitString = " courriel ";
                autoDepositAccountsLabel = "KEY.EMT.AUTODEPOSIT.REGISTER.SELECTACCOUNT.TITLE.ACC";
                almostDoneText = "Presque terminé!";
                checkInboxText = "Vérifiez votre boîte de réception.";
                youGetEmailText = "vous recevrez un courriel d’interac pour vérifier votre adresse courriel.";
                gotItButtonText = "j’ai compris!";
                gotItBtnCaps = "J’AI COMPRIS";
                confirmationAccountText = "seront automatiquement déposés dans le compte";
                confirmationTextOnceYouVerify = "après cette vérification, tous les virements interac vers l’adresse courriel";
                deleteEmailBtnCaps = "DELETE EMAIL";
                informationText = "Let’s get you set up! Simply enter your email address and choose a deposit account and you’ll be on your way.";
                maxRegistrationsError = "Vous pouvez uniquement inscrire un maximum de 5 adresses courriel au Dépôt automatique pour les virements Interac.";
            }
        }
    }

    /**
     * Request Money class which will be holding labels and/or other textual information related to request money screens
     */
    public static class RequestMoney {

        //All labels/other textual info required for current class should be declared and defined in static block
        public static String requestMoney, amountLabel, messageLabel,yourDepositAccount, amountInLineError, accountInLineError, maxAmountInLineError, amountErrorPartialText, amountLimitErrorPartialText,
                            accountErrorPartialText, errorIcon, requestMoneyAccountListTitle, requestMoneyAccountListTitleLabel, accountSplitByAccount, sendRequestButton, confirmationMessage, confirmationScreenSuccessText, sendAnotherRequestButton,
                            confirmationScreenYourRequestText, confirmationScreenStaticText, confirmationNumberLabel, reviewAndConfirm, reviewFromLabel, reviewAccountLabel, yourDetailsLabel, partialConfirmationText,
                            btnAllDoneCaps, btnSendAnotherRequestCaps, formTitle;

        static {
            if (isEnglish()) {
                amountLabel = "amount";
                requestMoney = "Request money";
                messageLabel = "Message";
                yourDepositAccount = "deposit account";
                amountInLineError = "Oops, you’ll need to enter an amount.";
                accountInLineError = "Your deposit account Error: Oops, you’ll need to select an account.";
                maxAmountInLineError = "Let’s try that again. Your request needs to be between $0.01 and $3,000.00.";
                amountErrorPartialText = "need to enter an amount.";
                amountLimitErrorPartialText = "Your request needs to be between";
                errorIcon = "Oops";
                accountErrorPartialText = "you’ll need to select an account";
                requestMoneyAccountListTitle = "your deposit account";
                requestMoneyAccountListTitleLabel = "Choose your deposit account";
                accountSplitByAccount = " account ";
                sendRequestButton = "send request";
                confirmationMessage = "Success!";
                confirmationScreenSuccessText = "Success! You're all set.";
                sendAnotherRequestButton = "send another request";
                confirmationScreenYourRequestText = "Your request for";
                confirmationScreenStaticText = "You’ll receive an email from INTERAC once your contact accepts this request and sends money.";
                confirmationNumberLabel = "Confirmation #";
                reviewAndConfirm = "Review and confirm";
                reviewFromLabel = "From";
                reviewAccountLabel = "Your deposit account";
                yourDetailsLabel = "Your name and email address";
                partialConfirmationText = "for $";
                btnAllDoneCaps = "ALL DONE!";
                btnSendAnotherRequestCaps = "SEND ANOTHER REQUEST";
                formTitle = "Request Money";

            } else if (isFrench()) {
                amountLabel = "montant";
                requestMoney = "Demander des fonds";
                messageLabel = "Message";
                yourDepositAccount = "Votre compte de dépôt";
                amountInLineError = "Oups, vous devez saisir un montant.";
                accountInLineError = "Oups, vous devez sélectionner un compte.";
                maxAmountInLineError = "Recommencez pour voir. Le montant de votre demande doit se situer entre";
                amountErrorPartialText = "saisir un montant.";
                amountLimitErrorPartialText = "votre demande doit se situer entre";
                errorIcon = "Oups";
                accountErrorPartialText = "Oups, vous devez sélectionner un compte.";
                requestMoneyAccountListTitle = "Compte de dépôt";
                requestMoneyAccountListTitleLabel = "Dans votre compte";
                accountSplitByAccount = " dépôt ";
                sendRequestButton = "envoyer la demande";
                confirmationMessage = "Bravo!";
                confirmationScreenSuccessText = "C’est fait. Bravo!";
                sendAnotherRequestButton = "nouvelle demande";
                confirmationScreenYourRequestText = "Votre demande de fonds de";
                confirmationScreenStaticText = "Vous recevrez un courriel de la part du service Virement INTERAC une fois que la demande aura été acceptée et que les fonds auront été envoyés.";
                confirmationNumberLabel = "Numéro de référence";
                reviewAndConfirm = "Review and confirm";
                reviewFromLabel = "From";
                reviewAccountLabel = "Your deposit account";
                yourDetailsLabel = "Your name and email address";
                partialConfirmationText = "for $";
                btnAllDoneCaps = "TERMINÉ!";
                btnSendAnotherRequestCaps = "SEND ANOTHER REQUEST";
                formTitle = "Demander des fonds";
            }
        }
    }

    /**
     * Receive Money class which will be holding labels and/or other textual information related to EMT History screens
     */
    public static class ReceiveMoney {

        //All labels/other textual info required for current class should be declared and defined in static block
        public static String formTitle, header1, header2, formAmountLabel, formAccountLabel, formSecurityQuestionLabel, formMessageLabel, accountInLineError, securityInlineError, securityQuestionLabel,
        reviewTitle, btnDepositMoney, fromLabel, depositConfirmText, btnAllDoneCaps, btnSetupNow, btnMaybeLater, btnNoThanks, autoDepositText, autoDepositInfoText;

        static {
            if (isEnglish()) {
                formTitle = "Deposit your e-Transfer";
                header1 = "You're receiving money from:";
                header2 = "Your e-Transfer details";
                formAmountLabel = "Amount";
                formAccountLabel = "To your account";
                formSecurityQuestionLabel = "Answer security question";
                formMessageLabel = "Message";
                accountInLineError = "Oops, double-check your account field.";
                securityInlineError = "Oops, you’ll need to tell us the answer.";
                securityQuestionLabel = "Security question";
                reviewTitle = "Review and confirm";
                btnDepositMoney = "DEPOSIT MONEY";
                fromLabel = "From";
                depositConfirmText = "deposited";
                btnAllDoneCaps = "ALL DONE!";
                btnSetupNow = "Set Up Now";
                btnMaybeLater = "Maybe Later";
                btnNoThanks = "No Thanks";
                autoDepositText = "Autodeposit";
                autoDepositInfoText = "Did you know money sent via Interac e-Transfer can automatically be deposited into your account? Autodeposit is safe, fast and takes the guesswork out of getting your money!";
            }
            else if (isFrench()) {
                formTitle = "Deposit your e-Transfer";
                header1 = "You're receiving money from:";
                header2 = "Your e-Transfer details";
                formAmountLabel = "Amount";
                formAccountLabel = "To your account";
                formSecurityQuestionLabel = "Answer security question";
                formMessageLabel = "Message";
                accountInLineError = "Oops, double-check your account field.";
                securityInlineError = "Oops, you’ll need to tell us the answer.";
                securityQuestionLabel = "Security question";
                reviewTitle = "Review and confirm";
                btnDepositMoney = "DEPOSIT MONEY";
                fromLabel = "From";
                depositConfirmText = "deposited";
                btnAllDoneCaps = "TERMINÉ!";
                btnSetupNow = "Set Up Now";
                btnMaybeLater = "Maybe Later";
                btnNoThanks = "No Thanks";
                autoDepositText = "Autodeposit";
                autoDepositInfoText = "Did you know money sent via Interac e-Transfer can automatically be deposited into your account? Autodeposit is safe, fast and takes the guesswork out of getting your money!";
            }
        }
    }

    /**
     * Receive Money class which will be holding labels and/or other textual information related to EMT History screens
     */
    public static class FulFillMoney {

        //All labels/other textual info required for current class should be declared and defined in static block
        public static String formTitle, header1, header2, header3, formAmountLabel, formRequesterMessageLabel, formAccountLabel, formMessageLabel, formNameAndEmailLabel, accountInLineError, includeMessage,
                reviewTitle, btnAcceptRequest, sendingToLabel, reviewEmailLabel, fulfillConfirmText, confirmationLabel, btnAllDoneCaps;

        static {
            if (isEnglish()) {
                formTitle = "Accept request";
                header1 = "You're sending money to:";
                header2 = "Request details";
                header3 = "Your e-Transfer details";
                formAmountLabel = "Amount";
                formRequesterMessageLabel = "Requester's Message";
                formAccountLabel = "From your account";
                formMessageLabel = "Message (optional)";
                formNameAndEmailLabel = "Your name and email address";
                accountInLineError = "Oops, you’ll need to select an account.";
                includeMessage = "Include a message";
                reviewTitle = "Review and confirm";
                btnAcceptRequest = "Accept request";
                sendingToLabel = "Sending to";
                reviewEmailLabel = "Your email address";
                fulfillConfirmText = "sent $";
                confirmationLabel = "Confirmation #";
                btnAllDoneCaps = "ALL DONE!";
            }
            else if (isFrench()) {
                formTitle = "Accept request";
                header1 = "You're sending money to:";
                header2 = "Request details";
                header3 = "Your e-Transfer details";
                formAmountLabel = "Amount";
                formRequesterMessageLabel = "Requester's Message";
                formAccountLabel = "From your account";
                formMessageLabel = "Message (optional)";
                formNameAndEmailLabel = "Your name and email address";
                accountInLineError = "Oops, you’ll need to select an account.";
                includeMessage = "Include a message";
                reviewTitle = "Review and confirm";
                btnAcceptRequest = "Accept request";
                sendingToLabel = "Sending to";
                reviewEmailLabel = "Your email address";
                fulfillConfirmText = "sent $";
                confirmationLabel = "Confirmation #";
                btnAllDoneCaps = "TERMINÉ!";
            }
        }
    }

    /**
     * EMTHistory class which will be holding labels and/or other textual information related to EMT History screens
     */
    public static class EMTHistory {

        //All labels/other textual info required for current class should be declared and defined in static block
        public static String categoriesTitle, helperText, moneyYouSentOption, moneySentTitle, moneyYouRequestedOption, moneyRequestedTitle, moneyYouReceivedOption, moneyReceivedTitle, eTransferDetailsTitle, requestDetailsTitle, receiveDetailsTitle, statusText, moneySentTypeText, moneyRequestedTypeText, contactEmailHeader, dateHeader, dateSentHeader, expiryDateHeader,
                confirmationNumberHeader, cancelETransferButton, cancelRequestButton, statusCancelled, statusInProgress, statusInvalidEmail, statusDeclined, statusDeposited, depositBackToAccount, btnCancelEMT, btnConfirmCancel;

        static {
            if (isEnglish()) {
                categoriesTitle = "e-Transfer history";
                helperText = "This history includes a maximum of 200 e-Transfers from the last 18 months. You can find older e-transfers in your bank statements.";
                moneyYouSentOption = "Money you sent";
                moneySentTitle = "Money you sent";
                moneyYouRequestedOption = "Money you requested";
                moneyRequestedTitle = "Money you requested";
                moneyYouReceivedOption = "Money you received";
                moneyReceivedTitle = "Money you received";
                eTransferDetailsTitle = "e-Transfer details";
                requestDetailsTitle = "Request details";
                receiveDetailsTitle = "e-Transfer details";
                statusText = "Status";
                moneySentTypeText = "Sent INTERAC e-Transfer";
                moneyRequestedTypeText = "Request Money";
                contactEmailHeader = "Your contact's email";
                dateHeader = "Date";
                dateSentHeader = "Date sent";
                expiryDateHeader = "Expiry date";
                confirmationNumberHeader = "Confirmation #";
                cancelETransferButton = "Cancel this e-Transfer";
                cancelRequestButton = "Cancel this request";
                statusCancelled = "CANCELLED";
                statusInProgress = "IN PROGRESS";
                statusInvalidEmail = "INVALID EMAIL";
                statusDeposited = "DEPOSITED";
                statusDeclined = "DECLINED";
                depositBackToAccount = "Deposit back to your account";
                btnCancelEMT = "CANCEL E-TRANSFER";
                btnConfirmCancel = "YES, CANCEL";

            }
            else if (isFrench()) {
                categoriesTitle = "histoire";
                helperText = "Cet historique affiche jusqu’à 200 virements effectués au cours des 18 derniers mois. Vous pouvez trouver les virements plus anciens dans vos relevés bancaires.";
                moneyYouSentOption = "Fonds envoyés";
                moneySentTitle = "Fonds envoyés";
                moneyYouRequestedOption = "Fonds demandés";
                moneyRequestedTitle = "Fonds demandés";
                moneyYouReceivedOption = "Fonds reçus";
                moneyReceivedTitle = "Fonds reçus";
                eTransferDetailsTitle = "Infos sur le virement";
                requestDetailsTitle = "Infos sur la demande";
                receiveDetailsTitle = "Infos sur le virement";
                statusText = "État";
                moneySentTypeText = "Virement INTERAC envoyé";
                moneyRequestedTypeText = "Demande de fonds";
                contactEmailHeader = "Courriel de la personne-ressource";
                dateHeader = "Date";
                dateSentHeader = "Date sent";
                expiryDateHeader = "Expiry date";
                confirmationNumberHeader = "Numéro de référence";
                cancelETransferButton = "Annuler le Virement INTERAC";
                cancelRequestButton = "Annuler le demande";
                statusCancelled = "ANNULÉ";
                statusInProgress = "EN COURS";
                statusInvalidEmail = "COURRIEL NON VALIDE";
                statusDeposited = "DÉPOSÉ";
                statusDeclined = "REFUS";
                depositBackToAccount = "Deposit back to your account";
                btnCancelEMT = "CANCEL E-TRANSFER";
                btnConfirmCancel = "YES, CANCEL";
            }
        }
    }


    /**
     * MoreMenuTab class which will be holding labels and/or other textual information related to More Menu Tab
     */
    public static class MoreMenuTab {

        //All labels/other textual info required for current class should be declared and defined in static block
        public static String helpSection, depositMoneySubsection, sendMoneyHelpSubsection, payBillsSubsection,
                transferMoneySubsection, requestMoneyHelpSubsection, craDirectDepositSubsection,
                overdraftProtectionSubsection, bmoAlertsSubsection, contactUsSection, faqsSubsection, findBranchSection,
                bookAppointmentSection, billPaymentSection, reviewBillPaymentSubsection, managePayeesSubsection,
                transfersSection, gloablMoneyTransferSection, interacSection, sendMoneySubsection, requestMoneySubsection, viewHistorySubsection,
                manageContactsSubsection, manageAutodepositSubsection, depositChequeSection,
                dailyDebitCardLimitsSection, makingDepositsSubsection, receivingMoneySubsection,
                withdrawingCashSubsection, payingInStoresSubsection, billsAndSendMoneySubsection,
                insightSettingsSection, manageCardsSection, statementOptionsSection, alertsSection,
                myCreditScoreSection, aboutTheAppSection, versionSubsection, securityAndPrivacySection,
                securitySubsection, privacySubsection, legalSubsection, openBankAccountSection,
                applyForCreditCardSection, applyForLineOfCreditSection, externalLinkModalAction,
                browseHelpSection, trySupportSection, searchFaqSection, viewDemosSection;

        static {
            if (isEnglish()) {
                helpSection = "Help and Support";
                browseHelpSection = "Browse help articles";
                trySupportSection = "Try our support tool";
                searchFaqSection = "Search FAQs";
                viewDemosSection = "View all digital demos";
                depositMoneySubsection = "Deposit money";
                sendMoneyHelpSubsection = "Send money";
                payBillsSubsection = "Pay bills";
                transferMoneySubsection = "Transfer money";
                requestMoneyHelpSubsection = "Request money";
                craDirectDepositSubsection = "CRA direct deposit";
                overdraftProtectionSubsection = "Overdraft protection";
                bmoAlertsSubsection = "BMO Alerts";
                contactUsSection = "Contact us";
                faqsSubsection = "FAQs";
                findBranchSection = "Find a branch/ATM";
                bookAppointmentSection = "Book an appointment";
                billPaymentSection = "Bill payments";
                reviewBillPaymentSubsection = "Review your bill payments";
                managePayeesSubsection = "Manage your payees";
                transfersSection = "Transfers";
                gloablMoneyTransferSection = "Global Money Transfer";
                interacSection = "INTERAC e-Transfer<sup>®</sup>";
                sendMoneySubsection = "Send money";
                requestMoneySubsection = "Request money";
                viewHistorySubsection = "View history";
                manageContactsSubsection = "Manage contacts";
                manageAutodepositSubsection = "Manage Autodeposit";
                depositChequeSection = "Deposit a cheque";
                dailyDebitCardLimitsSection = "Daily debit card limits";
                makingDepositsSubsection = "Making deposits";
                receivingMoneySubsection = "Receiving money";
                withdrawingCashSubsection = "Withdrawing cash";
                payingInStoresSubsection = "Paying in stores";
                billsAndSendMoneySubsection = "Bills and Sending money";
                insightSettingsSection = "Insight settings";
                manageCardsSection = "Manage cards";
                statementOptionsSection = "Statement options";
                alertsSection = "Alerts";
                myCreditScoreSection = "My Credit Score";
                aboutTheAppSection = "About the app";
                versionSubsection = "Version";
                securityAndPrivacySection = "Security and Privacy";
                securitySubsection = "Security";
                privacySubsection = "Privacy";
                legalSubsection = "Legal";
                openBankAccountSection = "Open a bank account";
                applyForCreditCardSection = "Apply for a credit card";
                applyForLineOfCreditSection = "Apply for a line of credit";
                externalLinkModalAction = "GO AHEAD";
            }
            else if (isFrench()) {
                helpSection = "Aide";
                browseHelpSection = "Voir les articles d’aide";
                trySupportSection = "Essayer outil de soutien";
                searchFaqSection = "Rechercher dans les FAQ";
                viewDemosSection = "Voir démos numériques";
                depositMoneySubsection = "Déposer des fonds";
                sendMoneyHelpSubsection = "Envoyer des fonds";
                payBillsSubsection = "Payer des factures";
                transferMoneySubsection = "Virer des fonds";
                requestMoneyHelpSubsection = "Demander des fonds";
                craDirectDepositSubsection = "Dépot direct de l'ARC";
                overdraftProtectionSubsection = "Protection de découvert";
                bmoAlertsSubsection = "Alertes BMO";
                contactUsSection = "Nous joindre";
                faqsSubsection = "FAQ";
                findBranchSection = "Trouver une succursale/un GA";
                bookAppointmentSection = "Prendre rendez-vous";
                billPaymentSection = "Paiements de facture";
                reviewBillPaymentSubsection = "Revue de mes paiements";
                managePayeesSubsection = "Mes fournisseurs";
                transfersSection = "Virements";
                gloablMoneyTransferSection = "Global Money Transfer";
                interacSection = "Virement INTERAC<sup>MD</sup>";
                sendMoneySubsection = "Envoyer de l'argent";
                requestMoneySubsection = "Demander des fonds";
                viewHistorySubsection = "Consulter l'historique";
                manageContactsSubsection = "Gérer les contacts";
                manageAutodepositSubsection = "Gérer le Dépôt automatique";
                depositChequeSection = "Déposer un chèque";
                dailyDebitCardLimitsSection = "Limites quotidiennes";
                makingDepositsSubsection = "Dépôts";
                receivingMoneySubsection = "Réception de fonds";
                withdrawingCashSubsection = "Retrait d’espèces";
                payingInStoresSubsection = "Paiements en magasin";
                billsAndSendMoneySubsection = "Factures et envoi de fonds";
                insightSettingsSection = "Info paramètres";
                manageCardsSection = "Gérer les cartes";
                statementOptionsSection = "Options de relevé";
                alertsSection = "Alertes";
                myCreditScoreSection = "Ma cote de crédit";
                aboutTheAppSection = "À propos de l'appli";
                versionSubsection = "Version";
                securityAndPrivacySection = "Sécurité et confidentialité";
                securitySubsection = "Sécurité";
                privacySubsection = "Confidentialité";
                legalSubsection = "Mentions légales";
                openBankAccountSection = "Un compte bancaire";
                applyForCreditCardSection = "Une carte de crédit";
                applyForLineOfCreditSection = "Demander une marge de crédit";
                externalLinkModalAction = "CONTINUER";
            }
        }
    }

    /**
     * Transfer class which will be holding labels and/or other textual information related to Transfers
     */
    public static class Transfer {
        //All labels/other textual info required for current class should be declared and defined in static block
        public static String transferOptionLabel, billPaymentOptionLabel, eTransferOptionLabel, fromYourAccount,
                toYourAccount, depositBackToYourAccount, listOfAccounts, listOfPayess, listOfContacts, amount,
                continueButton, allDoneButtonCaps, allDoneButtonLower, cancelTransaction, confirmCancelTransaction,
                dateFormatPattern, pendingLabel, invalidEmailLabel, cancelTransfer;

        static {
            if (isEnglish()) {
                transferOptionLabel = "TRANSFER";
                billPaymentOptionLabel = "PAY A BILL";
                eTransferOptionLabel = "INTERAC E-TRANSFER<sup>®</sup>";
                fromYourAccount = "From your account";
                toYourAccount = "To your account";
                depositBackToYourAccount = "Deposit back to your account";
                listOfAccounts = "List of accounts";
                listOfPayess = "List of payees";
                listOfContacts = "List of recipients";
                amount = "Amount";
                continueButton = "CONTINUE";
                allDoneButtonCaps = "ALL DONE";
                allDoneButtonLower = "All Done";
                cancelTransaction = "CANCEL";
                confirmCancelTransaction = "YES, CANCEL";
                dateFormatPattern = "MMM d, yyyy";
                pendingLabel = "IN PROGRESS";
                invalidEmailLabel = "INVALID EMAIL";
                cancelTransfer = "Cancel this e-Transfer";
            }
            else if (isFrench()) {
                transferOptionLabel = "VIREMENT";
                billPaymentOptionLabel = "PAYER UNE FACTURE";
                eTransferOptionLabel = "VIREMENT INTERAC<sup>MD</sup>";
                fromYourAccount = "De mon compte";
                toYourAccount = "À mon compte";
                depositBackToYourAccount = "Retourné à votre compte";
                listOfAccounts = "Liste des comptes";
                listOfPayess = "Liste de bénéficiaires";
                listOfContacts = "Liste de destinataire";
                amount = "Montant";
                continueButton = "CONTINUER";
                allDoneButtonCaps = "TERMINÉ";
                allDoneButtonLower = "Terminé";
                cancelTransaction = "ANNULER";
                confirmCancelTransaction = "OUI, L'ANNULER";
                dateFormatPattern = "d MMM yyyy";
                pendingLabel = "EN COURS";
                invalidEmailLabel = "COURRIEL NON VALIDE";
                cancelTransfer = "Annuler le Virement INTERAC";
            }
        }
    }

    /**
     * OpenAccount class which will be holding labels and/or other textual information related to Open Account
     */
    public static class OpenAccount {
        //All labels/other textual info required for current class should be declared and defined in static block
        public static String nextButton;

        static {
            if (isEnglish()) {
                nextButton = "Next";
            } else if (isFrench()) {
                nextButton = "Suivant";
            }
        }

    }

        /**
         * Alerts  class which will be holding labels and/or other textual information related to Alerts
         */
        public static class Alerts {
            //All labels/other textual info required for current class should be declared and defined in static block
            public static String alertPreferenceTxt, profileBreadCrumbLink, bmoAppAlertCardXpath,getAlertsOnAppHdr;

            static {
                if (isEnglish()) {

                    alertPreferenceTxt = "You can receive notifications via mobile text message and/or email.";
                    profileBreadCrumbLink = "Profile & Settings";
                    bmoAppAlertCardXpath = "Get notifications on this device";
                    getAlertsOnAppHdr = "Get notifications on this device";
                }
                else if (isFrench()) {
                    alertPreferenceTxt = "Vous pouvez recevoir des notifications par message texte mobile ou par courriel.";
                    profileBreadCrumbLink= "Profil et paramètres";
                    bmoAppAlertCardXpath = "Recevoir les notifications sur cet appareil";
                    getAlertsOnAppHdr = "Recevoir les notifications sur cet appareil";
                }
            }
    }

    /**
     *   Profile & Settings class which will be holding labels and/or other textual information related to Alerts
     */
    public static class ManageProfile {
        //All labels/other textual info required for current class should be declared and defined in static block
        public static String profileCardInfoText;

        static {
            if (isEnglish()) {

                profileCardInfoText = "If you'd like to update your info, exit the app and visit BMO's online banking website.";

            }
            else if (isFrench()) {
                profileCardInfoText= "Si vous souhaitez mettre à jour vos renseignements, quittez l’appli et consultez le site Web des Services bancaires en ligne de BMO.";

            }
        }
    }

}