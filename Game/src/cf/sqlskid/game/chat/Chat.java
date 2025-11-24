package cf.sqlskid.game.chat;

import java.awt.*;
import java.util.*;
import java.util.List;

public class Chat {

    private final HashMap<String[], Long[]> messages = new HashMap<>();

    /** Used as User MsgID */
    private Long sessionMessageCount = 0L;

    /**
     * Draws a message from player
     * @param graphics Java Graphics Object
     * @param x Pos X
     * @param y Pos Y
     * @param font Font
     * @param color Color
     * @param id MsgID
     */
    public void draw(Graphics graphics, int x, int y, Font font, Color color, long id)
    {
        Graphics2D g2d = (Graphics2D) graphics;
        g2d.setFont(font);
        g2d.setColor(color);

        Map.Entry<String[], Long[]> message = getMessage(id);
        String user = message.getKey()[0];
        String msg = message.getKey()[1];

        if(!user.equals(""))
        {
            g2d.drawString(user + ": " + msg, x, y);
        }
        else
        {
            g2d.drawString(msg, x, y);
        }
    }

    /**
     * Creates a new message
     * @param user Username
     * @param message Message
     * @param timeDisplayed Time for message to be displayed (ms)
     */
    public void createUser(String user, String message, long timeDisplayed)
    {
        messages.put(new String[] { user, message }, new Long[] { sessionMessageCount, System.currentTimeMillis(), System.currentTimeMillis() + timeDisplayed });
        sessionMessageCount++;
    }

    /**
     * Creates console message
     * @param message Message
     * @param timeDisplayed Time for message to be displayed (ms)
     */
    public void createConsole(String message, long timeDisplayed)
    {
        messages.put(new String[] { "", message }, new Long[] { sessionMessageCount, System.currentTimeMillis(), System.currentTimeMillis() + timeDisplayed });
        sessionMessageCount++;
    }

    /**
     * Gets User Message by MsgID
     * @param id MsgID
     * @return Message
     */
    public Map.Entry<String[], Long[]> getUser(long id)
    {
        for(Map.Entry<String[], Long[]> entry : messages.entrySet())
        {
            String[] key = entry.getKey();
            Long[] value = entry.getValue();

            if(!key[0].equals("") && value[0].equals(id))
            {
                return entry;
            }
        }

        return new AbstractMap.SimpleEntry<>(new String[] { "Unknown", "Message not found" }, new Long[] { System.currentTimeMillis(), -1L });
    }

    /**
     * Gets Console Message by MsgID
     * @param id MsgID
     * @return Message
     */
    public Map.Entry<String[], Long[]> getConsole(long id)
    {
        for(Map.Entry<String[], Long[]> entry : messages.entrySet())
        {
            String[] key = entry.getKey();
            Long[] value = entry.getValue();

            if(key[0].equals("") && value[0].equals(id))
            {
                return entry;
            }
        }

        return new AbstractMap.SimpleEntry<>(new String[] { "", "Message not found" }, new Long[] { System.currentTimeMillis(), -1L });
    }

    /**
     * Gets Message by MsgID
     * @param id MsgID
     * @return Message
     */
    public Map.Entry<String[], Long[]> getMessage(long id)
    {
        for(Map.Entry<String[], Long[]> entry : messages.entrySet())
        {
            String[] key = entry.getKey();
            Long[] value = entry.getValue();

            if(value[0].equals(id))
            {
                return entry;
            }
        }

        return new AbstractMap.SimpleEntry<>(new String[] { "Unknown", "Message not found" }, new Long[] { System.currentTimeMillis(), -1L });
    }

    /**
     * Removes a message by message data
     * @param user Username
     * @param message Message
     * @return True if more than 0 messages were removed
     */
    public boolean delete(String user, String message)
    {
        return messages.remove(new String[] { user, message }).length != 0;
    }

    /**
     * Removes a message by MsgID
     * @param id MsgID
     */
    public void delete(long id)
    {
        final List<Map.Entry<String[], Long[]>> removed = new ArrayList<>();

        for(Map.Entry<String[], Long[]> entry : messages.entrySet())
        {
            Long[] value = entry.getValue();

            if(value[0].equals(id))
            {
                removed.add(entry);
            }
        }

        removed.forEach(messages.entrySet()::remove);
    }

    /**
     * Removes outdated messages
     */
    public void deleteOutdated()
    {
        final List<Map.Entry<String[], Long[]>> removed = new ArrayList<>();

        for(Map.Entry<String[], Long[]> entry : messages.entrySet())
        {
            Long[] value = entry.getValue();

            if(System.currentTimeMillis() >= value[2])
            {
                removed.add(entry);
            }
        }

        removed.forEach(messages.entrySet()::remove);
    }

    /**
     * Returns all messages
     */
    public HashMap<String[], Long[]> getMessages()
    {
        return messages;
    }

    /**
     * Gets minimum and maximum id values for Messages
     */
    public long[] getMinMax()
    {
        long min = -1;
        long max = -1;

        for(Map.Entry<String[], Long[]> entry : messages.entrySet())
        {
            Long id = entry.getValue()[0];

            if(min == -1 || min >= id)
            {
                min = id;
            }

            if(max == -1 || max <= id)
            {
                max = id;
            }
        }

        return new long[] { min, max };
    }
}
