package local.zhcommandhints;

public final class ClientCommandHintsTest {
    private static void check(boolean passed, String name) {
        if (!passed) throw new AssertionError(name);
    }

    private static void texts(String input, int cursor, String expected) {
        var matches = ClientCommandHints.matches(input, cursor);
        StringBuilder actual = new StringBuilder();
        for (var candidate : matches) {
            if (actual.length() > 0) actual.append(',');
            actual.append(candidate.text()).append('@').append(candidate.start()).append(':').append(candidate.end());
        }
        if (expected.isEmpty()) {
            check(matches.isEmpty(), input + " expected none, got " + actual);
            return;
        }
        String[] expectedTokens = expected.split(",");
        check(matches.size() == expectedTokens.length, input + " size expected " + expectedTokens.length + ", got " + actual);
        for (String token : expectedTokens) {
            check(actual.toString().contains(token), input + " expected " + token + ", got " + actual);
        }
    }

    public static void main(String[] args) {
        check(ClientCommandHints.accepts("#fc"), "accept hash");
        check(!ClientCommandHints.accepts("/fc"), "reject slash");
        texts("#", 1, "fc@1:1,pm@1:1");
        texts("#f", 2, "fc@1:2");
        texts("#fc", 3, "");
        texts("#FC ", 4, "add@4:4,a@4:4,new@4:4,set@4:4,s@4:4,update@4:4,upd@4:4,del@4:4,d@4:4,delete@4:4,del_all@4:4,da@4:4,del-all@4:4,list@4:4,l@4:4,lst@4:4,rename@4:4,n@4:4,ren@4:4,recall@4:4,r@4:4,rec@4:4,goto@4:4,go@4:4,cycle@4:4,c@4:4,cyc@4:4,help@4:4,h@4:4,hlp@4:4");
        texts("#fc a", 5, "add@4:5");
        texts("#fc del_a", 9, "del_all@4:9");
        texts("#fc add ", 8, "");
        texts("#pm ", 4, "ci@4:4,rb@4:4,help@4:4");
        texts("#pm r", 5, "rb@4:5");
        texts("#unknown ", 9, "");
        texts("#fc add x", 5, "add@4:5");
        check(ClientCommandHints.isRoot("fc") && ClientCommandHints.isRoot("pm")
                && !ClientCommandHints.isRoot("pm ci"), "root detection");
        var paths = ClientCommandHints.paths();
        check(paths.contains("fc") && paths.contains("fc add") && paths.contains("pm") && paths.contains("pm help"),
                "editor paths");
        System.out.println("ClientCommandHintsTest passed");
    }
}
