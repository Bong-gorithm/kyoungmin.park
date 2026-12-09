package com.bongtu.simulation;

public class RobotBoundedInCircle {
    int[] position = { 0, 0 };
    char[] direction = { 'W', 'N', 'E', 'S' };
    int currentDirection = 1;

    public boolean isRobotBounded(String instructions) {

        char[] instructionArray = instructions.toCharArray();

        for (char instruction : instructionArray) {
            if (instruction != 'G') {
                this.turn(instruction);
            } else {
                this.move();
            }
        }

        return (position[0] == 0 && position[1] == 0) || currentDirection != 1;
    }

    private void turn(char instruction) {
        if (instruction == 'L') {
            if (currentDirection == 0) {
                currentDirection = 3;
            } else {
                currentDirection--;
            }
        } else {
            if (currentDirection == 3) {
                currentDirection = 0;
            } else {
                currentDirection++;
            }
        }
    }

    private void move() {
        if (currentDirection == 0) {
            position[0] = position[0] - 1;
        } else if (currentDirection == 1) {
            position[1] = position[1] + 1;
        } else if (currentDirection == 2) {
            position[0] = position[0] + 1;
        } else {
            position[1] = position[1] - 1;
        }
    }
}
