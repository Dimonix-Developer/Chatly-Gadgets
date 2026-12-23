summon minecraft:item_display ~ ~1 ~ {Tags:["chatly_gadget","chatly_lamp"],item:{id:"minecraft:paper",count:1,components:{"minecraft:item_model":"chatly_gadgets:smart_lamp"}}}
tellraw @s {"text":"Умная лампа размещена рядом с тобой.","color":"aqua"}
