package defpackage;

import com.getmaya.android.R;

/* renamed from: bB0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3004bB0 {
    public static final C3004bB0 a = new Object();

    public static C2753aB0 a(C6675pq2 c6675pq2, InterfaceC8873ye interfaceC8873ye) {
        if (interfaceC8873ye instanceof C8373we) {
            return new C2753aB0(1, c6675pq2.a(new Object[0], R.string.system_keycheck_ok), 1);
        }
        if (interfaceC8873ye instanceof C7623te) {
            return ((C7623te) interfaceC8873ye).b ? new C2753aB0(2, c6675pq2.a(new Object[0], R.string.system_keycheck_wrong_text), 2) : new C2753aB0(3, c6675pq2.a(new Object[0], R.string.system_keycheck_rejected), 2);
        }
        if (interfaceC8873ye instanceof C8123ve) {
            return new C2753aB0(4, c6675pq2.a(new Object[0], R.string.system_keycheck_not_allowed), 2);
        }
        if (interfaceC8873ye instanceof C7873ue) {
            return new C2753aB0(5, c6675pq2.a(new Object[0], R.string.system_keycheck_no_internet), 3);
        }
        if (!(interfaceC8873ye instanceof C8623xe)) {
            throw new RuntimeException();
        }
        int i = ((C8623xe) interfaceC8873ye).a;
        return i == 429 ? new C2753aB0(6, c6675pq2.a(new Object[0], R.string.system_keycheck_busy), 3) : i > 0 ? new C2753aB0(7, c6675pq2.a(new Object[]{String.valueOf(i)}, R.string.system_keycheck_unknown), 3) : new C2753aB0(7, c6675pq2.a(new Object[0], R.string.system_keycheck_unfinished), 3);
    }
}
