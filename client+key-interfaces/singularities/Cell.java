package example;

public abstract class Cell {

    //@ public instance accessible \inv : absVal;

    //@ public instance ghost int absVal;

    /*@  normal_behavior
        requires (false | true);
        ensures (true & (true ==> \result.absVal == 0));
        ensures \fresh(\singleton(\result.absVal));
        ensures \invariant_for(\result);
        assignable \nothing;
        */
    public static Cell init() {
        //NOTE: This is never called, it is only the interface for verification! The actual implementation is in ../key/Cell.java and proven with KeY. Therefore, assume false is ok here.
        //@ assume false;
        return null;
    }

    /*@  normal_behavior
        requires (false | true);
        ensures (true & (true ==> \result == this.absVal));
        assignable \strictly_nothing;
        accessible absVal;
        */
    public abstract int value();

    /*@  normal_behavior
        requires (false | true);
        ensures (true & (true ==> this.absVal == v));
        ensures \new_elems_fresh(\singleton(absVal));
        assignable absVal;
        */
    public abstract void set(int v);
}
