package defpackage;

import com.getmaya.android.R;

/* renamed from: v90, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8000v90 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8610xa2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8000v90(C8610xa2 c8610xa2, int i) {
        super(2);
        this.O = i;
        this.P = c8610xa2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    AbstractC2020Tk2.b(p13.h(R.string.settings_safety_faces_remove_title, new Object[]{this.P.b}, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC2020Tk2.b(p13.h(R.string.settings_safety_faces_remove_body, new Object[]{this.P.b}, to2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 0, 0, 131070);
                }
                return C0589Fq2.a;
            default:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    C1854Rv0 B = M03.B();
                    String g = p13.g(AbstractC2396Xa2.p(this.P.g) ? R.string.settings_safety_faces_link_contact : R.string.settings_safety_faces_change_contact, to3);
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(B, g, null, C1589Ph.c().q, to3, 0, 4);
                }
                return C0589Fq2.a;
        }
    }
}
