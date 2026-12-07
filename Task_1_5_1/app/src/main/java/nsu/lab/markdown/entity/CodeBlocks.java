package nsu.lab.markdown.entity;

import java.util.Objects;

public class CodeBlocks extends Element {
    private final String code;
    private final String language;

    private CodeBlocks(Builder builder) {
        this.code = builder.code.toString();
        this.language = builder.language;
    }

    @Override
    public String toString() {
        return "```" + language + '\n' +
                code + '\n' +
                "```";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CodeBlocks that = (CodeBlocks) o;
        return Objects.equals(code, that.code) && Objects.equals(language, that.language);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, language);
    }

    public static class Builder {
        private StringBuilder code;
        private String language;

        public Builder withLanguage(String lang) {
            language = lang;
            return this;
        }

        public Builder addLine(String line) {
            code.append(line);
            return this;
        }

        public CodeBlocks build() {
            return new CodeBlocks(this);
        }
    }
}
