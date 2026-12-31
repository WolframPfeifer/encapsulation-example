package example;

public abstract class LinkedCellList {

    //@ public instance accessible \inv : absVal;

    //@ public instance ghost \seq absVal;

    //@ public instance invariant (\forall int a;0<=a<((\seq) this.absVal).length; ((\seq) this.absVal)[a] instanceof Cell && \invariant_for((Cell)((\seq) this.absVal)[a]));

    /*@  normal_behavior
        requires (false | true);
        ensures (true & (true ==> \result.absVal == \seq_empty));
        ensures \fresh(\singleton(\result.absVal));
        ensures \invariant_for(\result);
        assignable \nothing;
        */
    public static LinkedCellList init() {
        //NOTE: This is never called, it is only the interface for verification! The actual implementation is in ../verifast/LinkedCellList.java and proven with VeriFast. Therefore, assume false is ok here.
        //@ assume false;
        return null;
    }

    /*@  normal_behavior
        requires (false | true);
        ensures (true & (true ==> this.absVal == \seq_concat(\old(this.absVal), \seq_singleton(v))));
        ensures \new_elems_fresh(\singleton(absVal));
        assignable absVal;
        */
    public abstract void add(Cell v);

    /*@  normal_behavior
        requires (false | this.absVal != \seq_empty);
        ensures (true & (this.absVal != \seq_empty ==> \result == this.absVal[this.absVal.length - 1]));
        ensures \invariant_for(\result);
        assignable \strictly_nothing;
        accessible absVal;
        */
    public abstract Cell getLast();
}
