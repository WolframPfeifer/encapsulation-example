package example;

public abstract class IntTreeSet {

    //@ public instance ghost \locset footprint;


    //@ public instance invariant \subset(this.*, this.footprint);


    //@ public instance accessible \inv : footprint;


    //@ public instance ghost \dl_intSet absVal;


    /*@  normal_behavior
        requires (false | true);
        ensures (true & (true ==> \result.absVal == \dl_emptyI()));
        ensures \fresh(\result.footprint);
        ensures \invariant_for(\result);
        assignable \nothing;
        */
    public static IntTreeSet init() {
        //NOTE: This is never called, it is only the interface for verification! The actual implementation is in ../universe/IntTreeSet.java and proven with Universe Types + KeY. Therefore, assume false is ok here.
        //@ assume false;
        return null;
    }

    /*@  normal_behavior
        requires (false | true);
        // ensures (true & (true ==> (\forall int x; (\dl_elementOfI(x, \old(this.absVal)) <==> \dl_elementOfI(x, this.absVal)) || x == v) && \dl_elementOfI(v, this.absVal)));
        ensures absVal == \dl_unionI(\old(absVal), \dl_singletonI(v));
        ensures \new_elems_fresh(footprint);
        assignable this.footprint;
        */
    public abstract void add(int v);

    /*@  normal_behavior
        requires (false | true);
        ensures (true & (true ==> \result == \dl_elementOfI(v, this.absVal)));
        assignable \strictly_nothing;
        accessible this.footprint;
        */
    public abstract boolean contains(int v);
}
