package com.quantum.steps.transactions;

/**
 * Purchase Message Centre Object Class
 */
public class MessageCentreTransaction {

    protected ThreadLocal<MessageCentreData> messageCentreData = new ThreadLocal<>();

    /**
     * Get the Message Centre Data Object
     */
    public MessageCentreData getMessageCentreData() {
        return messageCentreData.get();
    }

    /**
     * Set the Message Centre Data Object
     */
    public void setMessageCentreData(MessageCentreData messageCentreData) {
        this.messageCentreData.set(messageCentreData);
    }

    // Data start

    /**
     * Message Centre Data Transfer Object
     */
    public static class MessageCentreData {
        private Messages inbox;
        private Messages notices;
        private Messages submittedItems;
        private int totalMessageCount;

        public Messages getInbox() {
            return inbox;
        }

        public void setInbox(Messages inbox) {
            this.inbox = inbox;
        }

        public Messages getNotices() {
            return notices;
        }

        public void setNotices(Messages notices) {
            this.notices = notices;
        }

        public Messages getSubmittedItems() {
            return submittedItems;
        }

        public void setSubmittedItems(Messages submittedItems) {
            this.submittedItems = submittedItems;
        }

        public int getTotalMessageCount() {
            return totalMessageCount;
        }

        public void setTotalMessageCount(int totalMessageCount) {
            this.totalMessageCount = totalMessageCount;
        }

        public String getTotalMessageBubbleCount() {
            if (totalMessageCount < 99)
                return Integer.toString(totalMessageCount);
            else
                return "99";
        }
    }

    /**
     * Message Collection Data
     */
    public static class Messages {
        private int unreadMessageCount;
        private int totalMessageCount;

        public int getUnreadMessageCount() {
            return unreadMessageCount;
        }

        public void setUnreadMessageCount(int unreadMessageCount) {
            this.unreadMessageCount = unreadMessageCount;
        }

        public String getUnreadMessageBubbleCount() {
            if (unreadMessageCount < 99)
                return Integer.toString(unreadMessageCount);
            else
                return "99";
        }

        public int getTotalMessageCount() {
            return totalMessageCount;
        }

        public void setTotalMessageCount(int totalMessageCount) {
            this.totalMessageCount = totalMessageCount;
        }
    }

    // Data end
}