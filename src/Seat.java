class Seat {
    private final String id;
    private boolean isBooked;

    public Seat(String id) {
        this.id = id;
        this.isBooked = false;
    }

    public String getId() { return id; }
    public boolean isBooked() { return isBooked; }
    public void book() { this.isBooked = true; }

    @Override
    public String toString() {
        return id + (isBooked ? "[X]" : "[_]");
    }
}
