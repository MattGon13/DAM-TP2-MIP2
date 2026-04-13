# API usage
Here there are some information about the interaction with the TheCatAPI. For more information check the API documentation (https://thecatapi.com).

## API endpoints
- **Get images:** https://api.thecatapi.com/v1/images/search
- **Get single image:** https://api.thecatapi.com/v1/images/{image_id}
- **Breeds:** https://api.thecatapi.com/v1/breeds
- **Favourites:** https://api.thecatapi.com/v1/favourites

## Response format
### Images
[{
"id":"ebv",
"url":"https://cdn2.thecatapi.com/images/ebv.jpg",
"width":176,"height":540,
"breeds":[],
"favourite":{}
}]

### Single image
{
"id":"0XYvRd7oD",
"width":1204,"height":1445,
"url":"https://cdn2.thecatapi.com/images/0XYvRd7oD.jpg",
"breeds":[{
    "weight":{"imperial":"7  -  10","metric":"3 - 5"},
    "id":"abys","name":"Abyssinian",
    "temperament":"Active, Energetic, Independent, Intelligent, Gentle",
    "origin":"Egypt",
    "country_codes":"EG",
    "country_code":"EG",
    "life_span":"14 - 15",
    "wikipedia_url":"https://en.wikipedia.org/wiki/Abyssinian_(cat)"
}]
}

### Breeds 
[{"id":"ZocD-pQxd","url":"https://cdn2.thecatapi.com/images/ZocD-pQxd.jpg","width":880,"height":1100}]

### Favourites 
[{
"id":100038507,
"image_id":"E8dL1Pqpz",
"sub_id":null,
"created_at":"2022-07-10T12:24:39.000Z",
"image":{
    "id":"E8dL1Pqpz",
    "url":"https://cdn2.thecatapi.com/images/E8dL1Pqpz.jpg" 
    }
},
{ ... }]

## Create a favourite
- Request:
{
    "image_id":"id of the image",
    "sub_id":"optional unique id of your user"
}
- Response:
{
    "id":"unique-id-of-the-new-favourite"
}

## API key
The API key you need to use to interact with the API is located in the file apiKey/apiKey.md.
