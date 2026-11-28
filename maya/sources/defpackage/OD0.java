package defpackage;

/* loaded from: classes.dex */
public interface OD0 extends InterfaceC8341wW {
    default int b(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return h(new C7708tz0(interfaceC5459kz0, interfaceC5459kz0.getLayoutDirection()), new KV(f61, 2, 1, 2), I03.b(0, i, 7)).b();
    }

    default int c(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        int i2 = 1;
        return h(new C7708tz0(interfaceC5459kz0, interfaceC5459kz0.getLayoutDirection()), new KV(f61, i2, i2, 2), I03.b(0, i, 7)).b();
    }

    default int g(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return h(new C7708tz0(interfaceC5459kz0, interfaceC5459kz0.getLayoutDirection()), new KV(f61, 1, 2, 2), I03.b(i, 0, 13)).a();
    }

    J61 h(K61 k61, F61 f61, long j);

    default int i(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        int i2 = 2;
        return h(new C7708tz0(interfaceC5459kz0, interfaceC5459kz0.getLayoutDirection()), new KV(f61, i2, i2, 2), I03.b(i, 0, 13)).a();
    }
}
