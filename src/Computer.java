
public class Computer
{
    private int RAM, diskSpace, cpuSpeed;
    private String colour;

    public Computer(int RAM, int diskSpace, int cpuSpeed, String colour)
    {
        this.RAM = RAM;
        this.diskSpace = diskSpace;
        this.cpuSpeed = cpuSpeed;
        this.colour = colour;
    }

    public Computer()
    {
        RAM = 16;
        diskSpace = 256;
        cpuSpeed = 4;
        colour = "grey";

    }

    //Getters (Accessors)
    public int getRAM(){return RAM;}
    public int getCpuSpeed(){return cpuSpeed;}
    public int getDiskSpace(){return diskSpace;}
    public String getColour(){return colour;}

    public static void printHello(){System.out.println("hello");}

    //Setters (Mutators)
    public void setRAM(int newRAM)
    {
        if(newRAM > 128)
            newRAM = 128;
        RAM = newRAM;
    }
    public void setCpuSpeed(int newCPU){cpuSpeed = newCPU;}
    public void setDiskSpace(int newDiskSpace){diskSpace = newDiskSpace;}
    public void setColour(String newColour){colour = newColour;}

    public String toString()
    {
        String toReturn;
        toReturn = "This computer is ";
        toReturn = toReturn + colour;
        toReturn = toReturn + " and has " + RAM + " gb of RAM";
        toReturn = toReturn + ", " + diskSpace + " gb of disk space";
        toReturn = toReturn + ", and a " + cpuSpeed + "ghz processor";
        return(toReturn);
    }


}
