package org.example.view;

import java.util.ListResourceBundle;

public class Authors extends ListResourceBundle {
    @Override
    protected Object[][] getContents() {
        return new Object[][]{
                {"authors", new String[]{"John Doe", "Jane Smith"}},
                {"authors_pl", new String[]{"Jan Kowalski", "Anna Nowak"}}
        };
    }
}
