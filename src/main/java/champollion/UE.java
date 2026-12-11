package champollion;

import java.util.Objects;

public class UE {
    private final String myIntitule;

    public UE(String intitule) {
        myIntitule = intitule;
    }

    public String getIntitule() {
        return myIntitule;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UE)) {
            return false;
        }
        UE otherUE = (UE) other;
        return Objects.equals(myIntitule, otherUE.myIntitule);
    }

    @Override
    public int hashCode() {
        return Objects.hash(myIntitule);
    }
}
