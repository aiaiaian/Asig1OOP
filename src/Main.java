import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        LockerRoom room = readRoom(scanner);
        if (room==null){
            return;
        }
        room.printStatus();
        System.out.println("Commands: put name size, take name, where name, status, report, exit");
        while (scanner.hasNextLine()){
            String[] words = scanner.nextLine().trim().split(" +");
            if (words[0].equals("put") && words.length==3){
                Student student = new Student(words[1], toNumber(words[2]));
                if (room.put(student)==true){
                    Locker locker = room.where(words[1]);
                    System.out.println(words[1]+" -> locker "+locker.getNumber()+" ("+locker.getSize()+" l)");
                }
            }
            else if (words[0].equals("take") && words.length==2){
                Locker locker = room.take(words[1]);
                if (locker!=null){
                    System.out.println(words[1]+" took the bag from locker "+locker.getNumber());
                }
            }
            else if (words[0].equals("where") && words.length==2){
                Locker locker = room.where(words[1]);
                if (locker!=null){
                    System.out.println(words[1]+": locker "+locker.getNumber());
                }
            }
            else if (words[0].equals("status") && words.length==1){
                room.printStatus();
            }
            else if (words[0].equals("report") && words.length==1){
                room.printReport();
            }
            else if (words[0].equals("exit") && words.length==1){
                return;
            }
            else{
                System.out.println("Error: wrong command");
            }
        }
    }
    private static LockerRoom readRoom(Scanner scanner){
        System.out.println("Enter the number of lockers and then their sizes:");
        while (scanner.hasNextLine()){
            LockerRoom room = new LockerRoom(toNumber(scanner.nextLine().trim()));
            if (room.getCapacity()>0 && scanner.hasNextLine()){
                String[] sizes = scanner.nextLine().trim().split(" +");
                boolean ok = true;
                for (int i=0;i<sizes.length && ok==true;i++){
                    ok = room.addLocker(toNumber(sizes[i]));
                }
                if (ok==true && room.getCount()<room.getCapacity()){
                    System.out.println("Error: you must enter "+room.getCapacity()+" sizes");
                    ok = false;
                }
                if (ok==true){
                    return room;
                }
            }
            System.out.println("Enter the number of lockers and then their sizes again:");
        }
        return null;
    }
    private static int toNumber(String text){
        try{
            return Integer.parseInt(text);
        }
        catch (NumberFormatException e){
            return -1;
        }
    }
}
