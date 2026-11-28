package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.media.audiofx.EnvironmentalReverb;
import android.provider.MediaStore;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class JR2 {
    public static C1854Rv0 a;

    public static C9126ze2 a(int i) {
        if (i == 0) {
            return null;
        }
        try {
            EnvironmentalReverb environmentalReverb = new EnvironmentalReverb(0, i);
            environmentalReverb.setRoomLevel((short) -2200);
            environmentalReverb.setReverbLevel((short) -2600);
            environmentalReverb.setDecayTime(700);
            environmentalReverb.setDecayHFRatio((short) 400);
            environmentalReverb.setEnabled(true);
            if (environmentalReverb.getEnabled()) {
                File file = W5.a;
                W5.c("VENOM reverb ON session=" + i);
                return new C9126ze2(environmentalReverb, 6);
            }
            File file2 = W5.a;
            W5.c("VENOM reverb REFUSED — attached to session " + i + " but stayed disabled (likely no insert effects on USAGE_VOICE_COMMUNICATION)");
            try {
                environmentalReverb.release();
            } catch (Throwable unused) {
            }
            return null;
        } catch (Throwable th) {
            File file3 = W5.a;
            IB0.l("VENOM reverb UNAVAILABLE — ", th.getClass().getSimpleName(), ": ", th.getMessage());
            return null;
        }
    }

    public static final void b(ArrayList arrayList, JSONArray jSONArray) {
        JSONObject put;
        int size = arrayList.size();
        if (size != 0) {
            if (size != 1) {
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (!(((JSONObject) it.next()).opt("content") instanceof String)) {
                            JSONArray jSONArray2 = new JSONArray();
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                Object opt = ((JSONObject) it2.next()).opt("content");
                                if (opt instanceof JSONArray) {
                                    JSONArray jSONArray3 = (JSONArray) opt;
                                    int length = jSONArray3.length();
                                    for (int i = 0; i < length; i++) {
                                        jSONArray2.put(jSONArray3.get(i));
                                    }
                                } else if (opt instanceof String) {
                                    jSONArray2.put(new JSONObject().put("type", "text").put("text", opt));
                                }
                            }
                            put = new JSONObject().put("role", "user").put("content", jSONArray2);
                            jSONArray.put(put);
                        }
                    }
                }
                put = AbstractC8195vw.q("role", "user").put("content", SK.R(arrayList, "\n\n", null, null, G1.c0, 30));
                jSONArray.put(put);
            } else {
                jSONArray.put(arrayList.get(0));
            }
        }
        arrayList.clear();
    }

    public static ArrayList c(Context context, int i) {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor query = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "date_added", "date_modified"}, null, null, "date_added DESC");
            if (query != null) {
                try {
                    int columnIndexOrThrow = query.getColumnIndexOrThrow("_id");
                    int columnIndexOrThrow2 = query.getColumnIndexOrThrow("date_added");
                    int columnIndexOrThrow3 = query.getColumnIndexOrThrow("date_modified");
                    while (query.moveToNext() && arrayList.size() < i) {
                        long j = query.getLong(columnIndexOrThrow);
                        arrayList.add(new C4130fg0(j, ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), query.getLong(columnIndexOrThrow2), query.getLong(columnIndexOrThrow3)));
                    }
                    PZ2.s(query, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        PZ2.s(query, th);
                        throw th2;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }
}
