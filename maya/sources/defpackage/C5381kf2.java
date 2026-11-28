package defpackage;

/* renamed from: kf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5381kf2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ float P;
    public final /* synthetic */ InterfaceC0959Jf0 Q;
    public final /* synthetic */ InterfaceC0959Jf0 R;
    public final /* synthetic */ InterfaceC1063Kf0 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5381kf2(float f, C5802mM c5802mM, InterfaceC0959Jf0 interfaceC0959Jf0, C8569xQ1 c8569xQ1, int i, InterfaceC1063Kf0 interfaceC1063Kf0) {
        super(2);
        this.P = f;
        this.Q = c5802mM;
        this.R = interfaceC0959Jf0;
        this.U = c8569xQ1;
        this.T = i;
        this.S = interfaceC1063Kf0;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v13 ??, still in use, count: 1, list:
          (r3v13 ?? I:java.lang.Object) from 0x00b7: INVOKE (r1v4 ?? I:TO), (r3v13 ?? I:java.lang.Object) VIRTUAL call: TO.l0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:34)
        */
    @Override // defpackage.InterfaceC0959Jf0
    public final java.lang.Object j(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v13 ??, still in use, count: 1, list:
          (r3v13 ?? I:java.lang.Object) from 0x00b7: INVOKE (r1v4 ?? I:TO), (r3v13 ?? I:java.lang.Object) VIRTUAL call: TO.l0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r20v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:237)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5381kf2(C3816eQ1 c3816eQ1, float f, C5802mM c5802mM, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC1063Kf0 interfaceC1063Kf0, int i) {
        super(2);
        this.U = c3816eQ1;
        this.P = f;
        this.Q = c5802mM;
        this.R = interfaceC0959Jf0;
        this.S = interfaceC1063Kf0;
        this.T = i;
    }
}
