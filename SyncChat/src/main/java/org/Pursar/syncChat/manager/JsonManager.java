package org.Pursar.syncChat.manager;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.Pursar.syncChat.SyncChat;

import java.io.*;

public class JsonManager {

    private final SyncChat plugin;

    public JsonManager(SyncChat plugin) {
        this.plugin = plugin;
    }

    public byte[] serialize(JsonObject json) {
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            DataOutputStream dos = new DataOutputStream(out);
            dos.writeUTF(json.toString());

            return out.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public JsonObject deserialize(byte[] data) {
        try {
            ByteArrayInputStream in = new ByteArrayInputStream(data);
            DataInputStream dis = new DataInputStream(in);

            String jsonString = dis.readUTF();

            return JsonParser.parseString(jsonString).getAsJsonObject();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
