/**
 * Main object class for the fish processing program. Fish have 8 private members, 5 that are set directly or as a result
 * of information read in from the fish file, and three that track what dock, plant, or truck they've gone through.
 *
 * @author fostermiddleton
 */
public class Fish {
    /**
     * Name of the fish species. Includes:
     * Salmon, Lake Whitefish, Rainbow Trout, Tuna, Mackerel,
     * Atlantic Cod, Haddock, Yellow Perch, Tilapia and Walleye
     */
    private String fishName;
    /**
     * Name of the type of fish, based on their species. Includes:
     * Salmonidae, Cod, Scombridae, and Perch. Also stores the "DONE"
     * flag for the final flagging fish object.
     */
    private String fishType;
    /**
     * Weight of the fish in lbs
     */
    private double weight;
    /**
     * Length of the fish in inches
     */
    private double length;
    /**
     * Boolean of whether or not the fish has any notable defects
     */
    private boolean defects;
    /**
     * Integer storing the number of the dock the fish passes through; -1 when not assigned
     */
    private int dock = -1;
    /**
     * Integer storing the number of the plant the fish passes through; -1 when not assigned
     */
    private int plant = -1;
    /**
     * Integer storing the number of the truck the fish passes to; -1 when not assigned
     */
    private int truck = -1;

    /**
     * Fish constructor that sorts the file lines into the Fish members.
     * @param line takes in a string containing either the line of the file or "DONE"
     */
    public Fish(String line) {
        //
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

    /**
     * Setter for dock member
     * @param number integer of dock the fish is at
     */
    public void setDock(int number) {
        this.dock = number;
    }

    /**
     * Setter for the plant number
     * @param number integer of the plant the fish goes through
     */
    public void setPlant(int number) {
        this.plant = number;
    }

    /**
     * Setter for the truck number
     * @param number integer of the truck the fish goes through
     */
    public void setTruck(int number) {
        this.truck = number;
    }

    /**
     * Getter for the type of fish
     * @return String containing the type of fish
     */
    public String getType() {
        return fishType;
    }

    /**
     * Getter for the defect status
     * @return boolean of defect status; Y for has defects, N for no defects
     */
    public boolean getDefect() {
        return defects;
    }

    /**
     * Getter for the weight of the fish
     * @return double of the weight from the fish file
     */
    public double getWeight() {
        return weight;
    }

    /**
     * Getter for the length of the fish
     * @return double of the length from the fish file
     */
    public double getLength() {
        return length;
    }

    /**
     * Standard string construction method for all of the fish info
     * @return String containing all relevant fish information separated by tabs
     */
    public String info() {
        return fishName + "\t" + fishType + "\t" + weight + "\t" + length
                + "\t" + dock + "\t" + plant + "\t" + truck;
    }
}
