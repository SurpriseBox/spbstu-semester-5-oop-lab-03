import java.util.Map;

public class Translator {
    private final Map<String, String> dictionary;

    public Translator(Map<String, String> dictionary) {
        this.dictionary = dictionary;
    }

    public String translate(String text) {
        String trimmed = text.trim();
        if (trimmed.isEmpty()) {
            return "";
        }

        String[] tokens = trimmed.split("\\s+");
        StringBuilder result = new StringBuilder();
        int index = 0;
        while (index < tokens.length) {
            int matchLength = longestMatch(tokens, index);
            if (matchLength > 0) {
                String key = DictionaryLoader.phraseKey(tokens, index, index + matchLength);
                append(result, dictionary.get(key));
                index += matchLength;
            } else {
                append(result, tokens[index]);
                index++;
            }
        }
        return result.toString();
    }

    private int longestMatch(String[] tokens, int start) {
        int best = 0;
        for (int end = start + 1; end <= tokens.length; end++) {
            String key = DictionaryLoader.phraseKey(tokens, start, end);
            if (key.isEmpty()) {
                break;
            }
            if (dictionary.containsKey(key)) {
                best = end - start;
            }
        }
        return best;
    }

    private static void append(StringBuilder result, String part) {
        if (!result.isEmpty()) {
            result.append(' ');
        }
        result.append(part);
    }
}
