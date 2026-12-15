package org.firstinspires.ftc.teamcode;

import java.util.ArrayList;
public class TurnedAxisManager {
    ArrayList<TurnedAxisFunction> mappings;
    public TurnedAxisManager() {
        mappings = new ArrayList<TurnedAxisFunction>();
    }
    public void add(TurnedAxisFunction inputFunction) {
        mappings.add(inputFunction);
    }
    public double[] compute(double[] coordinates) {
        double[] coordinateList = coordinates;
        for (int i = 0; i < mappings.size(); i++) {
            TurnedAxisFunction layer = mappings.get(i);
            coordinateList = layer.method(coordinateList);
        }
        return(coordinateList);
    }
}