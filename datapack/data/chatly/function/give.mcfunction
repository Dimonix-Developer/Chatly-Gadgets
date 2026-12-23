give @s minecraft:paper[minecraft:item_model="chatly_gadgets:smart_speaker",minecraft:custom_data={chatly_gadget:"speaker"},minecraft:custom_name='{"text":"Умная колонка","italic":false}'] 1
give @s minecraft:paper[minecraft:item_model="chatly_gadgets:smartphone",minecraft:custom_data={chatly_gadget:"phone"},minecraft:custom_name='{"text":"Смартфон Chatly","italic":false}'] 1
give @s minecraft:paper[minecraft:item_model="chatly_gadgets:desktop_pc",minecraft:custom_data={chatly_gadget:"pc"},minecraft:custom_name='{"text":"Компьютер Chatly","italic":false}'] 1
give @s minecraft:paper[minecraft:item_model="chatly_gadgets:smart_tv",minecraft:custom_data={chatly_gadget:"tv"},minecraft:custom_name='{"text":"Умный телевизор","italic":false}'] 1
give @s minecraft:paper[minecraft:item_model="chatly_gadgets:security_camera",minecraft:custom_data={chatly_gadget:"camera"},minecraft:custom_name='{"text":"Камера безопасности","italic":false}'] 1
give @s minecraft:paper[minecraft:item_model="chatly_gadgets:smart_lamp",minecraft:custom_data={chatly_gadget:"lamp"},minecraft:custom_name='{"text":"Умная лампа","italic":false}'] 1
tellraw @s {"text":"Гаджеты выданы. Для размещения используй /trigger chatly_spk set 1 (или другой trigger из README).","color":"green"}
