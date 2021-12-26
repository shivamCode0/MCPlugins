/*
 * Decompiled with CFR 0.137.
 * 
 * Could not load the following classes:
 *  com.comphenix.protocol.PacketType
 *  com.comphenix.protocol.PacketType$Play
 *  com.comphenix.protocol.PacketType$Play$Client
 *  com.comphenix.protocol.events.PacketContainer
 *  com.comphenix.protocol.reflect.StructureModifier
 *  io.netty.buffer.ByteBuf
 */
package me.KevinW1998.SafeCommandBlock;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.reflect.StructureModifier;
import io.netty.buffer.ByteBuf;
import java.io.UnsupportedEncodingException;

public class CommandPacketParser {
    public static int readVarInt(ByteBuf buf) {
        byte nextByte;
        int varInt = 0;
        int counter = 0;
        do {
            nextByte = buf.readByte();
            varInt |= (nextByte & 127) << counter++ * 7;
            if (counter <= 5) continue;
            throw new RuntimeException("VarInt too big");
        } while ((nextByte & 128) == 128);
        return varInt;
    }

    public static boolean isCommandBlockPacket(PacketContainer packet) {
        if (packet.getType() == PacketType.Play.Client.CUSTOM_PAYLOAD) {
            return ((String)packet.getStrings().read(0)).equals("MC|AdvCdm");
        }
        return false;
    }

    public static String getCmd(PacketContainer packet) {
        if (!CommandPacketParser.isCommandBlockPacket(packet)) {
            throw new IllegalArgumentException("Wrong type of packet, expected custom payload!");
        }
        ByteBuf buf = ((ByteBuf)packet.getModifier().withType(ByteBuf.class).read(0)).duplicate();
        buf.readInt();
        buf.readInt();
        buf.readInt();
        int cmdLen = CommandPacketParser.readVarInt(buf);
        byte[] cmdBuf = new byte[cmdLen];
        buf.readBytes(cmdBuf);
        try {
            return new String(cmdBuf, "UTF-8");
        }
        catch (UnsupportedEncodingException e) {
            throw new IllegalStateException("Failed to convert Command text to UTF-8!", e);
        }
    }
}

