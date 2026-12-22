public class LockerRoom {
    private Locker[] lockers;
    private int count;
    public LockerRoom(int capacity){
        if (capacity<1 || capacity>1000){
            System.out.println("Error: a number of lockers must be 1-1000");
            capacity=0;
        }
        this.lockers = new Locker[capacity];
        this.count=0;
    }
    public int getCapacity(){
        return lockers.length;
    }
    public int getCount(){
        return count;
    }
    public boolean addLocker(int size){
        if (count >= lockers.length){
            System.out.println("Error: locker room is full");
            return false;
        }
        int number = count+1;
        Locker locker = new Locker(number, size);
        if (locker.getSize()==0){
            return false;
        }
        lockers[count] = locker;
        count++;
        return true;
    }
    private Locker findLocker(String name){
        for (int i=0;i<count;i++){
            if (lockers[i].isFree()==false && lockers[i].getOwner().getName().equals(name)){
                return lockers[i];
            }
        }
        return null;
    }
    public boolean put(Student student){
        if (student==null || student.getName().equals("") || student.getBagSize()==0){
            return false;
        }
        if (findLocker(student.getName())!=null){
            System.out.println("Error: "+student.getName()+" already has a locker");
            return false;
        }
        Locker best = null;
        for (int i=0;i<count;i++){
            if (lockers[i].isFree()==true && lockers[i].getSize()>=student.getBagSize()){
                if (best==null || lockers[i].getSize()<best.getSize()){
                    best = lockers[i];
                }
            }
        }
        if (best==null){
            System.out.println("Error: no free locker for "+student.getName());
            return false;
        }
        return best.put(student);
    }
    public Locker where(String name){
        Locker locker = findLocker(name);
        if (locker==null){
            System.out.println("Error: "+name+" has no locker");
        }
        return locker;
    }
    public Locker take(String name){
        Locker locker = where(name);
        if (locker!=null){
            locker.take();
        }
        return locker;
    }
    public void printStatus(){
        for (int i=0;i<count;i++){
            System.out.println(lockers[i].getInfo());
        }
    }
    public void printReport(){
        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int empty = 0;
        for (int i=0;i<count;i++){
            if (lockers[i].isFree()==true){
                System.out.println(lockers[i].getInfo());
                freeVolume = freeVolume+lockers[i].getSize();
            }
            else{
                System.out.println(lockers[i].getInfo()+", empty "+lockers[i].getEmptySpace()+" l");
                occupied++;
                occupiedVolume = occupiedVolume+lockers[i].getSize();
                empty = empty+lockers[i].getEmptySpace();
            }
        }
        int bags = occupiedVolume-empty;
        System.out.println("Occupied lockers: "+occupied+" of "+count);
        System.out.println("Free volume: "+freeVolume+" l");
        System.out.println("Occupied volume: "+occupiedVolume+" l (bags "+bags+" l, empty "+empty+" l)");
    }
}
