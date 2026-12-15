class Hero {
    private Movement movement;

    void setMovement(Movement movement) {
        this.movement = movement;
    }

    String move(String from, String to) {
        return movement.execute(from, to);
    }
}
