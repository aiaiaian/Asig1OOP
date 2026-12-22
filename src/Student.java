public class Student {
    private String name;
    private int bagSize;
    public Student(String name,int bagSize){
        this.name=name;
        if (name==null || name.equals("")){
            System.out.println("Error: a student must have a name");
            this.name="";
        }
        setBagSize(bagSize);
    }
    public void setBagSize(int bagSize){
        if (bagSize<1 || bagSize>100){
            System.out.println("Error: a bag must have 1-100 l");
        }
        else{
            this.bagSize=bagSize;
        }
    }
    public String getName(){
        return this.name;
    }
    public int getBagSize(){
        return this.bagSize;
    }
}
