## Sebastian

## Romeo

## Lukas

**Collection name:** `cars`  
**Java class name:** `Car`  
**Required fields:** `name`, `manufacturer`

### Fields

| Field          | Type    | Required |
|----------------|---------|----------|
| `name`         | String  | Yes      |
| `manufacturer` | String  | Yes      |
| `color`        | String  | No       |
| `year`         | Integer | No       |

### JSON schema

```json 
{
  $jsonSchema: {
    required: [
      'name',
      'manufacturer'
    ],
    properties: {
      name: {
        bsonType: 'string'
      },
      manufacturer: {
        bsonType: 'string'
      }
    }
  }
}
```