public class Fun implements Exclamation {
    private String partyName;
    private String exclamationMessage;
    private String[] attendees;
    private static int eventsCreated = 0;

    public Fun(String partyName, String exclamationMessage, String[] attendees) {
        this.partyName = partyName;
        this.exclamationMessage = exclamationMessage;
        this.attendees = attendees;
        eventsCreated++;
    }

    public String getPartyName() {
        return partyName;
    }

    public void setPartyName(String partyName) {
        this.partyName = partyName;
    }

    public String getExclamationMessage() {
        return exclamationMessage;
    }

    public void setExclamationMessage(String exclamationMessage) {
        this.exclamationMessage = exclamationMessage;
    }

    public String[] getAttendees() {
        return attendees;
    }

    public void setAttendees(String[] attendees) {
        this.attendees = attendees;
    }

    public static int getEventsCreated() {
        return eventsCreated;
    }

    @Override
    public void exclaim(int times) {
        for (int i = 0; i < times; i++) {
            System.out.println(getExclamationMessage());
        }
    }

    @Override
    public String toString() {
        String toReturn = "This fun is called " + getPartyName() + " and there are " + getAttendees().length + " people here!\nThe people here are:";
        for (String attendee : getAttendees()) {
            toReturn += "\n\n" + attendee;
        }
        return toReturn + "\n";
    }
}
