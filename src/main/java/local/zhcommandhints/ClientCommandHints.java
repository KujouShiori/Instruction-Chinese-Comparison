package local.zhcommandhints;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/** Candidate source for the client-only # commands: Tweakeroo #fc and Litematica #pm. */
public final class ClientCommandHints {
    public static final String PREFIX = "#";

    public record Candidate(int start, int end, String text) {}

    private static final Map<String, List<String>> CHILDREN = Map.ofEntries(
            Map.entry("fc", List.of(
                    "add", "a", "new", "set", "s", "update", "upd", "del", "d", "delete",
                    "del_all", "da", "del-all", "list", "l", "lst", "rename", "n", "ren",
                    "recall", "r", "rec", "goto", "go", "cycle", "c", "cyc", "help", "h", "hlp")),
            Map.entry("pm", List.of("ci", "rb", "help")));

    private ClientCommandHints() {}

    public static boolean accepts(String input) {
        return input != null && input.startsWith(PREFIX);
    }

    public static boolean isRoot(String token) {
        return CHILDREN.containsKey(token);
    }

    public static List<Candidate> matches(String input, int cursor) {
        List<Candidate> result = new ArrayList<>();
        if (!accepts(input)) return result;
        int limit = Math.max(0, Math.min(cursor, input.length()));
        String before = input.substring(0, limit);
        if (before.length() == 1) {
            for (String root : CHILDREN.keySet()) {
                result.add(new Candidate(1, 1, root));
            }
            return result;
        }
        int rootEnd = 1;
        while (rootEnd < before.length() && !Character.isWhitespace(before.charAt(rootEnd))) rootEnd++;
        String root = before.substring(1, rootEnd).toLowerCase(Locale.ROOT);
        if (rootEnd == before.length()) {
            for (String candidate : CHILDREN.keySet()) {
                if (candidate.startsWith(root) && !candidate.equals(root)) {
                    result.add(new Candidate(1, rootEnd, candidate));
                }
            }
            return result;
        }
        if (!CHILDREN.containsKey(root)) return result;
        int subStart = rootEnd;
        while (subStart < before.length() && Character.isWhitespace(before.charAt(subStart))) subStart++;
        List<String> children = CHILDREN.get(root);
        if (subStart == before.length()) {
            for (String child : children) result.add(new Candidate(subStart, subStart, child));
            return result;
        }
        int subEnd = subStart;
        while (subEnd < before.length() && !Character.isWhitespace(before.charAt(subEnd))) subEnd++;
        if (subEnd != before.length()) return result;
        String prefix = before.substring(subStart).toLowerCase(Locale.ROOT);
        for (String child : children) {
            if (child.startsWith(prefix) && !child.equals(prefix)) {
                result.add(new Candidate(subStart, subEnd, child));
            }
        }
        return result;
    }

    public static Set<String> paths() {
        Set<String> result = new TreeSet<>();
        for (Map.Entry<String, List<String>> root : CHILDREN.entrySet()) {
            String key = root.getKey();
            result.add(key);
            for (String child : root.getValue()) result.add(key + " " + child);
        }
        return result;
    }
}
