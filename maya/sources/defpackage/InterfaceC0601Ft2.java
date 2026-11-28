package defpackage;

/* renamed from: Ft2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0601Ft2 {
    boolean a();

    long b(AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3);

    AbstractC7869ud m(long j, AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3);

    AbstractC7869ud o(long j, AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3);

    default AbstractC7869ud p(AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        return m(b(abstractC7869ud, abstractC7869ud2, abstractC7869ud3), abstractC7869ud, abstractC7869ud2, abstractC7869ud3);
    }
}
