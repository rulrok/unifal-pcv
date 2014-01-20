package util;

/**
 * This file is part of programminggeeks.permutation.

 *   programminggeeks.permutation is free software: you can redistribute it and/or modify
 *   it under the terms of the GNU General Public License as published by
 *   the Free Software Foundation, either version 3 of the License, or
 *   (at your option) any later version.

 *   programminggeeks.permutation is distributed in the hope that it will be useful,
 *   but WITHOUT ANY WARRANTY; without even the implied warranty of
 *   MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *   GNU General Public License for more details.
 *   @author saurabh
 *
 */
public class DirectionalEntity implements Comparable<DirectionalEntity> {
	
	private String entity;
	
	private int dir; // can be -1 or 1 depending on the position
	
	public DirectionalEntity(String entity, int dir) {
		this.entity = entity;
		this.dir = dir;
	}
	
	public DirectionalEntity() {
		// TODO Auto-generated constructor stub
	}
	

	@Override
	public int compareTo(DirectionalEntity directionalEntity) {
		return (this.entity.compareTo(directionalEntity.entity));
	}
	
	public void reverseDir() {
		this.dir = dir * (-1);
	}

	public String getEntity() {
		return entity;
	}

	public int getDir() {
		return dir;
	}

}