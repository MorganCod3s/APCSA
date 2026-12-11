package U3T1;

public class Person {
    private String firstName;
    private String lastName;
    private int meetings;

    public Person(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
        meetings = 0;

    }

    public String firstName(){
        return firstName;
    }

    public String lastName(){
        return lastName;
    }

    public void meet(Person person2){
        System.out.println("Hello, my name is " + firstName + "\nHi, my name is " + (person2.firstName()));
        meetings++;
        int otherMeetingCt = person2.getMeetings();
        person2.setMeetings(otherMeetingCt + 1);

        
    }
    public void setMeetings(int newMeetings){
        meetings = newMeetings;
    }
    public int getMeetings(){
        return meetings;
    }
}
