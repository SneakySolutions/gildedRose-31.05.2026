package com.gildedrose;

class GildedRose {
    private final int MAX_QUALITY = 50;

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    // I would put this inside the ITEM itself (keep just the for loop here) because I like rich models, but I need to kill the Goblin for that so.. next time
    public void updateQuality() {
        for (Item item : items) {
            if (item.name.equals("Sulfuras, Hand of Ragnaros") ) {
                continue;
            }

            item.sellIn = item.sellIn - 1;

            int qualityModifier = item.sellIn >= 0 ? 1 : 2;

            switch (item.name) {
                case "Aged Brie": {
                    item.quality = Math.min(item.quality + qualityModifier, MAX_QUALITY);
                    continue;
                }
                case "Backstage passes to a TAFKAL80ETC concert": {
                    updateQualityForBackstagePasses(item);
                    continue;
                }
                case "Conjured Mana Cake": {
                    item.quality = Math.max(item.quality - 2 * qualityModifier, 0);
                    continue;
                }
                default: {
                    item.quality = Math.max(item.quality - qualityModifier, 0);
                }
            }
        }
    }

    private void updateQualityForBackstagePasses(Item item) {
        if (item.sellIn < 0) {
            item.quality = 0;
        } else if (item.quality < MAX_QUALITY) {
            if (item.sellIn < 6) {
                item.quality = Math.min(item.quality + 3, MAX_QUALITY);
            } else if (item.sellIn < 11) {
                item.quality = Math.min(item.quality + 2, MAX_QUALITY);
            } else {
                item.quality = Math.min(item.quality + 1, MAX_QUALITY);
            }
        }
    }
}
