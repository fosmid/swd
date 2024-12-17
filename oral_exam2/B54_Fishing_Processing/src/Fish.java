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
        if (line.equals("DONE")) {
            this.fishType = "DONE";
        } else {
            String info[] = line.split(",");
            this.fishName = info[0];

            switch (info[0]) {
                case "Salmon", "Lake Whitefish", "Rainbow Trout" -> fishType = "Salmonidae";
                case "Tuna", "Mackerel" -> fishType = "Scombridae";
                case "Atlantic Cod", "Haddock" -> fishType = "Cod";
                case "Yellow Perch", "Tilapia", "Walleye" -> fishType = "Perch";
            }

            this.weight = Double.parseDouble(info[1]);
            this.length = Double.parseDouble(info[2]);

            if (info[3].equals("Y")) {
                defects = true;
            } else if (info[3].equals("N")) {
                defects = false;
            }

        }
    }

    public void setDock(int number) {
        this.dock = number;
    }

    public void setPlant(int number) {
        this.plant = number;
    }

    public void setTruck(int number) {
        this.truck = number;
    }

    public String getType() {
        return fishType;
    }

    public boolean getDefect() {
        return defects;
    }

    ;

    public double getWeight() {
        return weight;
    }

    public double getLength() {
        return length;
    }

    public String info() {
        return fishName + "\t" + fishType + "\t" + weight + "\t" + length
                + "\t" + dock + "\t" + plant + "\t" + truck;
    }
}
