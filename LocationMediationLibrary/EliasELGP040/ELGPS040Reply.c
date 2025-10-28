typedef struct _ELGPS040REPLY
{
     char TRAN_CODE_040         [9];
     char ERROR_FLAG_040        [1];
     char MSG_040               [80];
     char MATCH_TYPE            [1]; /* A = Address, Z = Zipcode */
     char MATCH_TYPE_DATA       [137];     
} ELGPS040REPLY;

