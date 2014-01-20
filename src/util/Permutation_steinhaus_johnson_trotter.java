package util;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import util.DirectionalEntity;

/**
 * This file is part of programminggeeks.permutation.
 *
 * programminggeeks.permutation is free software: you can redistribute it and/or
 * modify it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or (at your
 * option) any later version.
 *
 * programminggeeks.permutation is distributed in the hope that it will be
 * useful, but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU General
 * Public License for more details.
 *
 * @author saurabh
 *
 */
public class Permutation_steinhaus_johnson_trotter {

    private final List<DirectionalEntity> entityList = new ArrayList<DirectionalEntity>();

    private final TreeSet<String> permutacoes = new TreeSet<String>();
    private StringBuilder globalBuilder = new StringBuilder();

    private BigInteger numPermutations = new BigInteger("0");

    private final ArrayList<DirectionalEntity> sortedList = new ArrayList<DirectionalEntity>();

    public Permutation_steinhaus_johnson_trotter(String str) {
        for (int x = 0; x < str.length(); x++) {
            DirectionalEntity entity = new DirectionalEntity(String.valueOf(str.charAt(x)), -1);
            entityList.add(entity);
        }

        Collections.sort(entityList);

        sortedList.addAll(entityList);
        Collections.reverse(sortedList);

//        //1st Permutation: SortedList
        for (DirectionalEntity e : entityList) {
//            System.out.print(e.getEntity() + " ");
            globalBuilder.append(e.getEntity());
        }
        permutacoes.add(globalBuilder.toString());
        globalBuilder.setLength(0);

//        System.out.println("");
        numPermutations = numPermutations.add(BigInteger.ONE);
    }

    public void getPermutation() {
        while (true) {
            DirectionalEntity mobileDirectionalEntity = getMaxMobileDirectionalEntity();
            if (mobileDirectionalEntity == null) {
                // all permutations have been found
//                System.out.println("Total permutations: " + numPermutations);
                break;
            }
            if (mobileDirectionalEntity.getDir() == 1) {
                // Swap this with the right element in the list
                int positionInOriginalList = entityList.indexOf(mobileDirectionalEntity);
                entityList.set(positionInOriginalList, entityList.get(positionInOriginalList + 1));
                entityList.set(positionInOriginalList + 1, mobileDirectionalEntity);
            } else {
                // Swap this with the left element in the list
                int positionInOriginalList = entityList.indexOf(mobileDirectionalEntity);
                entityList.set(positionInOriginalList, entityList.get(positionInOriginalList - 1));
                entityList.set(positionInOriginalList - 1, mobileDirectionalEntity);
            }

//            // We have got a unique permutation - print this
            for (DirectionalEntity e : entityList) {
//            System.out.print(e.getEntity() + " ");
                globalBuilder.append(e.getEntity());
            }
            permutacoes.add(globalBuilder.toString());
            globalBuilder.setLength(0);
//            System.out.println("");
            numPermutations = numPermutations.add(BigInteger.ONE);

            // Now reverse the direction of all the numbers greater than mobileDirectionalNumber
            for (DirectionalEntity e : entityList) {
                if (mobileDirectionalEntity.compareTo(e) < 0) {
                    e.reverseDir();
                }
            }
        }
    }

    /**
     * Gets the mobile directional number by checking the numbers in decreasing
     * order of magnitude
     *
     * @return mobileDirectionalNumber, if it is exist, else null
     */
    private DirectionalEntity getMaxMobileDirectionalEntity() {
        for (DirectionalEntity dirEntity : sortedList) {
            DirectionalEntity maxDirEntity = dirEntity;
            // Now check for the position of maxDirNum in original List
            // to see if this maxDirNum is actually a mobile directional number
            int positionInOriginalList = entityList.indexOf(maxDirEntity);
            if ((maxDirEntity.getDir() == -1 && (positionInOriginalList != 0 && entityList.get(positionInOriginalList - 1).compareTo(maxDirEntity) < 0)
                    || (maxDirEntity.getDir() == 1 && (positionInOriginalList != entityList.size() - 1 && entityList.get(positionInOriginalList + 1).compareTo(maxDirEntity) < 0)))) {
                // This is the max mobile directional number - return this
                return maxDirEntity;
            }
        }
        return null; // No more mobile directional numbers exist. All the permutations have been found.
    }

    public TreeSet<String> getPermutacoes() {
        return permutacoes;
    }

 
}
