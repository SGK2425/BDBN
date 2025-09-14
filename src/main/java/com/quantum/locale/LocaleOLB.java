package com.quantum.locale;

public class LocaleOLB extends LocaleBase {

    /**
     * eTransfer class which will be holding labels and/or other textual information related to eTransfer screen
     */
    public static class EMTLanding {

        //All labels/other textual info required for current class should be declared and defined in static block
        public static String sendMoney, requestMoney, manageAutoDeposit, cancelEtransfer;

        static {
            if (isEnglish()) {
                sendMoney = "Send e-Transfer";
                requestMoney = "Request money";
                manageAutoDeposit = "Manage Autodeposit";
                cancelEtransfer = "Cancel E-Transfer";

            } else if (isFrench()) {
                sendMoney = "Envoyer de l’argent";
                requestMoney = "Demander des fonds";
                manageAutoDeposit = "Gérer le Dépôt automatique";
                cancelEtransfer = "Annulation de virement";
            }
        }
    }

    /**
     * Auto deposit class which will be holding labels and/or other textual information related to auto deposit screens
     */
    public static class AutoDeposit {

        //All labels/other textual info required for current class should be declared and defined in static block
        public static String registerLabel, almostDoneText, deleteText, emailAddressText, autoDepositNoRegistrationText, registerNewEmailText,
                autoDepositRegistrationRow, partialConfirmationText, errorMessageText, adRegistrationText3, autoDepositNoteText;

        static {
            if (isEnglish()) {
                registerLabel = "Register";
                emailAddressText = "Email address:";
                almostDoneText = "Almost done!";
                deleteText = "Delete";
                autoDepositNoRegistrationText = "You haven't registered an email yet...";
                registerNewEmailText = "Register new email";
                autoDepositRegistrationRow = "add";
                partialConfirmationText = "Almost done! Check your inbox.";
                errorMessageText = "Please correct the highlighted fields below before continuing.\n" + "Close";
                adRegistrationText3 = "Let's get you set up. Simply enter your email address and choose a deposit account and you'll be on your way.";
                autoDepositNoteText = "Note: People will see the name you've registered with us when you send and receive e-Transfers.";

            } else if (isFrench()) {
                registerLabel = "inscription";
                almostDoneText = "Presque terminé!";
                almostDoneText = "Nous avons presque terminé!";
                deleteText = "Supprimer";
                autoDepositNoRegistrationText = "Vous n?avez pas encore inscrit d?adresse courriel...";
                registerNewEmailText = "Inscrire une nouvelle adresse courriel";
                autoDepositRegistrationRow = "add";
                partialConfirmationText = "Nous avons presque terminé! Vérifiez votre boîte de réception.";
                errorMessageText = "Les champs en surbrillance contiennent des données incorrectes, veuillez les corriger.\n" + "Close";
                adRegistrationText3 = "Configurons la fonction. Vous n?avez qu?à entrer votre adresse courriel et à sélectionner un compte de dépôt, et vous serez prêt à l?utiliser.";
                autoDepositNoteText = "Remarque : Les gens verront le nom avec lequel vous vous inscrivez lorsque vous enverrez ou recevrez des virements ";

            }
        }
    }

    /**
     * EMTHistory class which will be holding labels and/or other textual information related to EMT History screens
     */
    public static class EMTHistory {

        //All labels/other textual info required for current class should be declared and defined in static block
        public static String categoriesTitle, helperText, moneySentTitle, moneyYouRequestedOption, statusCancelled, btnCancelEMT, helperTextPartial;

        static {
            if (isEnglish()) {
                categoriesTitle = "Interac e-Transfer History";
                helperText = "This history includes a maximum of 200 e-Transfers from the last 18 months. You can find older e-transfers in your bank statements.";
                helperTextPartial = "This history includes";
                moneySentTitle = "Money you sent";
                moneyYouRequestedOption = "Money you requested";
                statusCancelled = "CANCELLED";
                btnCancelEMT = "Cancel";

            } else if (isFrench()) {
                categoriesTitle = "Consulter l'histoire";
                helperText = "Cet historique affiche jusqu’à 200 virements effectués au cours des 18 derniers mois. Vous pouvez trouver les virements plus anciens dans vos relevés bancaires.";
                helperTextPartial = "Cet historique affiche";
                moneySentTitle = "Fonds envoyés";
                moneyYouRequestedOption = "Fonds reçus";
                statusCancelled = "ANNULÉ";
                btnCancelEMT = "CANCEL E-TRANSFER";
            }
        }
    }

    /**
     * Request Money class which will be holding labels and/or other textual information related to request money screens
     */
    public static class RequestMoney {

        //All labels/other textual info required for current class should be declared and defined in static block
        public static String amountLabel, messageLabel, yourDepositAccount, accountErrorPartialText, confirmationMessage, partialConfirmationText,
                verifyRequestText, recipient, recipientName, recipientEmailAddress, requestMoneyInfoText, yourEmailAddress, cancelRequestMoneyHeader,
                cancelRequestMoneyConfirmationText, sendAnotherRequest, moneyRequestRowText;

        static {
            if (isEnglish()) {
                amountLabel = "*Amount:";
                messageLabel = "Message:";
                recipient = "Recipient:";
                recipientName = "*Recipient name:";
                recipientEmailAddress = "*Recipient email address:";
                yourDepositAccount = "*Deposit account:";
                yourEmailAddress = "Your email address:";
                cancelRequestMoneyConfirmationText = "Your request for money has been cancelled";
                moneyRequestRowText = "MoneyRequest";
                accountErrorPartialText = "you’ll need to select an account";
                sendAnotherRequest = "request for money";
                confirmationMessage = "Your request for money has been sent";
                verifyRequestText = "Verify your Request Money details";
                partialConfirmationText = "Success! Your Interac® request for money is complete. A notification email will be sent and the money will be automatically deposited into your bank account once the request is accepted.\n" +
                        "Your confirmation number is %s";
                cancelRequestMoneyHeader = "Cancel Request";
                requestMoneyInfoText = "Who are you requesting money from? Enter their information below. They'll get an email from Interac® with your request." +
                        "\n\nYou can have up to 10 pending requests for money at a time.";

            } else if (isFrench()) {
                amountLabel = "montant";
                messageLabel = "Message";
                recipient = "Recipient:";
                recipientName = "*Recipient name:";
                recipientEmailAddress = "*Recipient email address:";
                yourDepositAccount = "Votre compte de dépôt";
                yourEmailAddress = "Your email address:";
                cancelRequestMoneyConfirmationText = "Your request for money has been cancelled";
                moneyRequestRowText = "MoneyRequest";
                accountErrorPartialText = "Oups, vous devez sélectionner un compte.";
                sendAnotherRequest = "request for money";
                confirmationMessage = "Bravo!";
                verifyRequestText = "Verify your Request Money details";
                partialConfirmationText = "Success! Your Interac® request for money is complete. A notification email will be sent and the money will be automatically deposited into your bank account once the request is accepted.\n" +
                        "Your confirmation number is %s";
                cancelRequestMoneyHeader = "Cancel Request";
                requestMoneyInfoText = "Who are you requesting money from? Enter their information below. They'll get an email from Interac® with your request." +
                        "\n\nYou can have up to 10 pending requests for money at a time.";

            }
        }
    }
}



