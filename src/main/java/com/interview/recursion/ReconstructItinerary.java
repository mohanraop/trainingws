package com.interview.recursion;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Date 03/08/2016
 * @author mohan rao
 *
 * Reconstruct itinerary based on tickets: starting at JFK use every ticket exactly once, preferring the
 * lexicographically smallest itinerary. Tickets are sorted and tried in order with backtracking, so the first
 * complete itinerary found is the smallest one.
 * Time complexity exponential in the worst case (O(E^2) when no backtracking is needed), space O(E).
 *
 * https://leetcode.com/problems/reconstruct-itinerary/
 */
public class ReconstructItinerary {

    record Itinerary(String start, String dest) {
        static final Comparator<Itinerary> ORDER =
                Comparator.comparing(Itinerary::start).thenComparing(Itinerary::dest);
    }

    public List<String> findItinerary(String[][] tickets) {
        List<Itinerary> input = new ArrayList<>();
        for (String[] ticket : tickets) {
            input.add(new Itinerary(ticket[0], ticket[1]));
        }
        input.sort(Itinerary.ORDER);
        List<String> output = new ArrayList<>();
        boolean[] used = new boolean[input.size()];
        findItineraryUtil(input, used, "JFK", output, 0);
        return output;
    }

    boolean findItineraryUtil(List<Itinerary> input, boolean[] used, String end, List<String> output, int count) {
        if (count == used.length) {
            output.add(end);
            return true;
        }
        for (int i = 0; i < input.size(); i++) {
            if (used[i]) {
                continue;
            }
            Itinerary itr = input.get(i);
            if (itr.start().equals(end)) {
                output.add(itr.start());
                used[i] = true;
                if (findItineraryUtil(input, used, itr.dest(), output, count + 1)) {
                    return true;
                }
                used[i] = false;
                output.removeLast();
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String[][] input = {{"MUC", "LHR"}, {"JFK", "MUC"}, {"SFO", "SJC"}, {"LHR", "SFO"}};
        ReconstructItinerary ri = new ReconstructItinerary();
        System.out.println(String.join(" ", ri.findItinerary(input)));
    }
}
