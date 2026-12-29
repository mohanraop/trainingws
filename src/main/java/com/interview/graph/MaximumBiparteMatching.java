package com.interview.graph;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Maximum bipartite matching of candidates to jobs using augmenting paths (Kuhn's algorithm / DFS):
 * a candidate takes a free job, or takes a job whose current holder can be re-matched elsewhere.
 *
 * Time complexity - O(V * E)
 * Space complexity - O(V)
 *
 * http://www.geeksforgeeks.org/maximum-bipartite-matching/
 */
public class MaximumBiparteMatching {

    public int findMaxMatching(Map<Integer,List<Integer>> jobApplications, List<Integer> allJobs){
        
        //job -> candidate currently holding it
        Map<Integer,Integer> match = new HashMap<>();
        int maxMatch = 0;
        for(Integer candidate : jobApplications.keySet()){
            if(matchJobs(candidate, jobApplications, match, new HashSet<>())){
                maxMatch++;
            }
        }
        return maxMatch;
    }
    
    private boolean matchJobs(Integer candidate, Map<Integer,List<Integer>> jobApplications,Map<Integer,Integer> match,Set<Integer> jobsSeen){
    
        for(int job : jobApplications.getOrDefault(candidate, List.of())){
            //Set.add returns false if this job was already tried in the current augmenting search
            if(!jobsSeen.add(job)){
                continue;
            }
            Integer holder = match.get(job);
            if(holder == null || matchJobs(holder, jobApplications, match, jobsSeen)){
                match.put(job, candidate);
                return true;
            }
        }
        return false;
    }
    
    public static void main(String[] args){
        Map<Integer,List<Integer>> jobApplications = new HashMap<>();
        jobApplications.put(0, List.of(10, 11, 13));
        jobApplications.put(1, List.of(10));
        jobApplications.put(2, List.of(12));
        jobApplications.put(3, List.of(12, 10, 11));
        MaximumBiparteMatching mbm = new MaximumBiparteMatching();
        List<Integer> allJobs = List.of(10, 11, 12, 13);
        System.out.println(mbm.findMaxMatching(jobApplications, allJobs));
    }
}
