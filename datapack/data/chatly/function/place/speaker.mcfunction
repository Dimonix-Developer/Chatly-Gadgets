summon minecraft:item_display ~ ~1 ~ {Tags:["chatly_gadget","chatly_speaker"],item:{id:"minecraft:paper",count:1,components:{"minecraft:item_model":"chatly_gadgets:smart_speaker"}}}
tellraw @s {"text":"Умная колонка размещена рядом с тобой.","color":"aqua"}
