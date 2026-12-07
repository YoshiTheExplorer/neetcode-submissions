class BrowserHistory {
    Deque<String> visited;
    Deque<String> toBeVisited;
    String origin;

    public BrowserHistory(String homepage) {
        visited = new ArrayDeque<>();
        toBeVisited = new ArrayDeque<>();
        origin = homepage;
        visited.push(homepage);
    }

    public void visit(String url) {
        visited.push(url);
        toBeVisited.clear();
    }

    public String back(int steps) {
        while (steps > 0 && visited.size() > 1) {
            toBeVisited.push(visited.pop());
            steps--;
        }
        return visited.peek();
    }

    public String forward(int steps) {
        while (steps > 0 && !toBeVisited.isEmpty()) {
            visited.push(toBeVisited.pop());
            steps--;
        }
        return visited.peek();
    }
}