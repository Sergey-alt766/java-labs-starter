package edu.course.lab04;

public final class IssueId {

    private final String code;
    private final int number;

    public IssueId(String code, int number) {
        if (code == null) {
            throw new NullPointerException("Code must not be null");
        }
        this.code = code;
        this.number = number;
    }

    public String getCode() {
        return code;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        IssueId that = (IssueId) o;
        return number == that.number && code.equals(that.code);
    }

    @Override
    public int hashCode() {
        int result = code.hashCode();
        result = 31 * result + number;
        return result;
    }

    @Override
    public String toString() {
        return "IssueId{" + code + ":" + number + "}";
    }
}