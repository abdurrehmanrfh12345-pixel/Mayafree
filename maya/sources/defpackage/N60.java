package defpackage;

import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class N60 {
    public static final Set a = AbstractC7835uU1.h("red", "laal", "lal", "crimson", "scarlet");

    public static JSONArray a() {
        return new JSONArray().put(AbstractC8195vw.q("role", "user").put("content", new JSONArray().put(new JSONObject().put("type", "text").put("text", "What colour fills this picture? Answer with the one word.")).put(AbstractC8195vw.q("type", "image_url").put("image_url", new JSONObject().put("url", "data:image/jpeg;base64,/9j/4AAQSkZJRgABAQAAAQABAAD/2wBDAAUDBAQEAwUEBAQFBQUGBwwIBwcHBw8LCwkMEQ8SEhEPERETFhwXExQaFRERGCEYGh0dHx8fExciJCIeJBweHx7/2wBDAQUFBQcGBw4ICA4eFBEUHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh4eHh7/wAARCABgAGADASIAAhEBAxEB/8QAHwAAAQUBAQEBAQEAAAAAAAAAAAECAwQFBgcICQoL/8QAtRAAAgEDAwIEAwUFBAQAAAF9AQIDAAQRBRIhMUEGE1FhByJxFDKBkaEII0KxwRVS0fAkM2JyggkKFhcYGRolJicoKSo0NTY3ODk6Q0RFRkdISUpTVFVWV1hZWmNkZWZnaGlqc3R1dnd4eXqDhIWGh4iJipKTlJWWl5iZmqKjpKWmp6ipqrKztLW2t7i5usLDxMXGx8jJytLT1NXW19jZ2uHi4+Tl5ufo6erx8vP09fb3+Pn6/8QAHwEAAwEBAQEBAQEBAQAAAAAAAAECAwQFBgcICQoL/8QAtREAAgECBAQDBAcFBAQAAQJ3AAECAxEEBSExBhJBUQdhcRMiMoEIFEKRobHBCSMzUvAVYnLRChYkNOEl8RcYGRomJygpKjU2Nzg5OkNERUZHSElKU1RVVldYWVpjZGVmZ2hpanN0dXZ3eHl6goOEhYaHiImKkpOUlZaXmJmaoqOkpaanqKmqsrO0tba3uLm6wsPExcbHyMnK0tPU1dbX2Nna4uPk5ebn6Onq8vP09fb3+Pn6/9oADAMBAAIRAxEAPwDzKiiiviT+oAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKAP//Z")))));
    }

    public static K7 b(String str, AbstractC7552tM0 abstractC7552tM0) {
        K7 k7;
        if (abstractC7552tM0 instanceof C7302sM0) {
            String str2 = ((C7302sM0) abstractC7552tM0).a;
            if (!AbstractC1564Pa2.x(str2, "लाल", false)) {
                StringBuilder sb = new StringBuilder();
                int length = str2.length();
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        char lowerCase = i < str2.length() ? Character.toLowerCase(str2.charAt(i)) : ' ';
                        if ('a' <= lowerCase && lowerCase < '{') {
                            sb.append(lowerCase);
                        } else {
                            if (a.contains(sb.toString())) {
                                break;
                            }
                            sb.setLength(0);
                        }
                        if (i == length) {
                            break;
                        }
                        i++;
                    }
                }
                k7 = new K7(false, AbstractC2628Zg2.l(str, " answered but did not name the colour of the test picture, so it probably cannot see images. It said: \"", AbstractC1564Pa2.p0(120, str2), "\""));
            }
            return new K7(true, str.concat(" can see: it named the colour of the test picture."));
        }
        if (abstractC7552tM0 instanceof C7052rM0) {
            k7 = new K7(false, AbstractC2628Zg2.l(str, " did not take the picture (", AbstractC1564Pa2.p0(160, ((C7052rM0) abstractC7552tM0).a), ")."));
        } else {
            if (!(abstractC7552tM0 instanceof C6803qM0)) {
                throw new RuntimeException();
            }
            k7 = new K7(false, AT0.i("Could not check ", str, " right now (", AbstractC1564Pa2.p0(160, ((C6803qM0) abstractC7552tM0).a), ")."));
        }
        return k7;
    }
}
