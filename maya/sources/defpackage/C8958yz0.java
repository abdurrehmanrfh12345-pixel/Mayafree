package defpackage;

import java.io.IOException;

/* renamed from: yz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C8958yz0 extends IOException {
    public boolean N;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.IOException, yz0] */
    public static C8958yz0 a() {
        return new IOException("Protocol message had invalid UTF-8.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.IOException, xz0] */
    public static C8708xz0 b() {
        return new IOException("Protocol message tag had invalid wire type.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.IOException, yz0] */
    public static C8958yz0 c() {
        return new IOException("CodedInputStream encountered a malformed varint.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.IOException, yz0] */
    public static C8958yz0 d() {
        return new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.IOException, yz0] */
    public static C8958yz0 e() {
        return new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
