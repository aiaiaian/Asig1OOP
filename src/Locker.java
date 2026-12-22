public class Locker {
    private int number;
    private int size;
    private Student owner;
    public Locker(int number,int size){
        this.number=number;
        this.size=size;
        this.owner=null;
        if (size<1 || size>100){
            System.out.println("Error: a locker size must be 1-100");
            this.size=0;
        }
    }
    public int getNumber(){
        return number;
    }
    public int getSize(){
        return size;
    }
    public Student getOwner(){
        return owner;
    }
    public boolean isFree(){
        if (this.owner==null){
            return true;
        }
        else{
            return false;
        }
    }
    public Student take(){
        if (this.owner==null){
            return null;
        }
        else {
            Student oldOwner = this.owner;
            this.owner = null;
            return oldOwner;
        }
    }
    public boolean put(Student student){
        if (student != null && isFree()==true && student.getBagSize()>0 && student.getBagSize()<=this.size){
            this.owner=student;
            return true;
        }
        else{
            return false;
        }
    }
    public int getEmptySpace(){
        if (isFree()==true){
            return this.size;
        }
        else{
            return (this.size-this.owner.getBagSize());
        }
    }
    public String getInfo(){
        String info = "Locker "+number+" ("+size+" l): ";
        if (isFree()==true){
            return info+"free";
        }
        else{
            return info+owner.getName()+", bag "+owner.getBagSize()+" l";
        }
    }

}
