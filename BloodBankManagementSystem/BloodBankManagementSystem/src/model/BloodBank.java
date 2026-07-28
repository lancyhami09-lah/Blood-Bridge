package model;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * BloodBank.java
 * --------------
 * Represents the blood stock inventory of the blood bank.
 * Internally, it keeps a Map where:
 *   key   = blood group (e.g. "A+", "O-")
 *   value = number of units currently available
 *
 * All 8 standard blood groups are created automatically with 0 units
 * when a BloodBank object is created, so the stock table is always
 * complete right from the start.
 */
public class BloodBank {

    // LinkedHashMap keeps the blood groups in the order we insert them,
    // so "View Blood Stock" always prints them in a consistent order.
    private Map<String, Integer> stock;

    /**
     * Constructor - initializes all 8 standard blood groups with 0 units.
     */
    public BloodBank() {
        stock = new LinkedHashMap<>();
        stock.put("A+", 0);
        stock.put("A-", 0);
        stock.put("B+", 0);
        stock.put("B-", 0);
        stock.put("AB+", 0);
        stock.put("AB-", 0);
        stock.put("O+", 0);
        stock.put("O-", 0);
    }

    /**
     * Checks whether the given String is one of the 8 valid blood groups.
     *
     * @param bloodGroup the blood group to check (should already be uppercase/trimmed)
     * @return true if it is a recognized blood group
     */
    public boolean isValidBloodGroup(String bloodGroup) {
        return stock.containsKey(bloodGroup);
    }

    /**
     * Adds units to the stock of a given blood group (e.g. after a donation).
     *
     * @param bloodGroup the blood group to add stock to
     * @param units      number of units to add (should be positive)
     */
    public void addUnits(String bloodGroup, int units) {
        int current = stock.getOrDefault(bloodGroup, 0);
        stock.put(bloodGroup, current + units);
    }

    /**
     * Checks if there are enough units available for a given blood group.
     *
     * @param bloodGroup    the blood group to check
     * @param unitsRequired the number of units needed
     * @return true if enough stock is available
     */
    public boolean hasEnoughStock(String bloodGroup, int unitsRequired) {
        int available = stock.getOrDefault(bloodGroup, 0);
        return available >= unitsRequired;
    }

    /**
     * Reduces stock for a blood group (used when blood is issued to a patient).
     * This will only succeed if there is enough stock available - it will
     * never let the stock go negative.
     *
     * @param bloodGroup    the blood group to reduce
     * @param unitsRequired number of units to remove
     * @return true if the reduction was successful, false if not enough stock
     */
    public boolean reduceUnits(String bloodGroup, int unitsRequired) {
        if (!hasEnoughStock(bloodGroup, unitsRequired)) {
            return false;
        }
        int current = stock.get(bloodGroup);
        stock.put(bloodGroup, current - unitsRequired);
        return true;
    }

    /**
     * Returns the internal stock map so it can be displayed to the user.
     * (Returned directly since this is a simple, beginner-friendly project;
     * in a larger project you might return an unmodifiable copy instead.)
     */
    public Map<String, Integer> getStock() {
        return stock;
    }
}
