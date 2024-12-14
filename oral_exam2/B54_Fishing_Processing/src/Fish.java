public class Fish {
    private String fishName;
    private String fishType;
    private double weight;
    private double length;
    private boolean defects;
    private int dock = -1;
    private int plant = -1;
    private int truck = -1;
    public Fish(String line) {
        if (line.equals("DONE")){
            this.fishType = "DONE";
        }
        else{
            String info[] = line.split(",");
            this.fishName = info[0];

            switch (info[0]) {
                case "Salmon" -> fishType = "Salmonidae";
                case "Rainbow Trout" -> fishType = "Salmonidae";
                case "Lake Whitefish" -> fishType = "Salmonidae";
                case "Tuna" -> fishType = "Scombridae";
                case "Mackerel" -> fishType = "Scombridae";
                case "Atlantic Cod" -> fishType = "Cod";
                case "Haddock" -> fishType = "Cod";
                case "Yellow Perch" -> fishType = "Perch";
                case "Tilapia" -> fishType = "Perch";
                case "Walleye" -> fishType = "Perch";
            }

            this.weight = Double.parseDouble(info[1]);
            this.length = Double.parseDouble(info[2]);

            if (info[3] == "Y"){defects = true;}
            else if (info[3] == "N" ){ defects = false;}

        }
    }

    public void setDock(int number){
        this.dock = number;
    }

    public void setPlant(int number){
        this.plant = number;
    }

    public void setTruck(int number){
        this.truck = number;
    }

    public String getType(){
        return fishType;
    }
    public boolean getDefect() { return defects; };

    public double getWeight() { return weight;}
    public double getLength() { return length;}
}
