package defpackage;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;

/* renamed from: rl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7151rl {
    public final long a;

    public C7151rl(long j) {
        this.a = j;
    }

    public static C7151rl a(BufferedReader bufferedReader) {
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    return jsonReader.peek() == JsonToken.STRING ? new C7151rl(Long.parseLong(jsonReader.nextString())) : new C7151rl(jsonReader.nextLong());
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } finally {
            jsonReader.close();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7151rl) {
            return this.a == ((C7151rl) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return ((int) ((j >>> 32) ^ j)) ^ 1000003;
    }

    public final String toString() {
        return AbstractC5894mj.h(this.a, "}", new StringBuilder("LogResponse{nextRequestWaitMillis="));
    }
}
