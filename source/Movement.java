interface Movement {
    String execute(String from, String to);
}

class Walking implements Movement {
    public String execute(String from, String to) {
        return "Герой идёт пешком: " + from + " → " + to;
    }
}

class Riding implements Movement {
    public String execute(String from, String to) {
        return "Герой едет на лошади: " + from + " → " + to;
    }
}

class Flying implements Movement {
    public String execute(String from, String to) {
        return "Герой летит: " + from + " → " + to;
    }
}
