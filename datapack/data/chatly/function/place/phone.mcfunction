summon minecraft:item_display ~ ~1 ~ {Tags:["chatly_gadget","chatly_phone"],item:{id:"minecraft:paper",count:1,components:{"minecraft:item_model":"chatly_gadgets:smartphone"}}}
tellraw @s {"text":"Смартфон размещён рядом с тобой.","color":"aqua"}
