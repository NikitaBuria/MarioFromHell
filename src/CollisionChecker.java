// Moves an entity by its velocity and stops it at solid tiles.
// Each axis is moved and resolved separately, so the entity can slide along walls and floors.
public class CollisionChecker {

    private static final int TILE_SIZE = GameScene.TILE_SIZE;

    private final TileManager tileManager;

    public CollisionChecker(TileManager tileManager) {
        this.tileManager = tileManager;
    }

    public void move(Entity entity) {
        entity.x += (int) Math.round(entity.velocityX);
        resolveHorizontal(entity);

        entity.y += (int) Math.round(entity.velocityY);
        entity.onGround = false;
        resolveVertical(entity);
    }

    private void resolveHorizontal(Entity entity) {
        int top = Math.floorDiv(entity.y, TILE_SIZE);
        int bottom = Math.floorDiv(entity.y + entity.height - 1, TILE_SIZE);

        if (entity.velocityX > 0) {
            int column = Math.floorDiv(entity.x + entity.width - 1, TILE_SIZE);
            if (anySolidInColumn(column, top, bottom)) {
                entity.x = column * TILE_SIZE - entity.width;
                entity.velocityX = 0;
            }
        } else if (entity.velocityX < 0) {
            int column = Math.floorDiv(entity.x, TILE_SIZE);
            if (anySolidInColumn(column, top, bottom)) {
                entity.x = (column + 1) * TILE_SIZE;
                entity.velocityX = 0;
            }
        }
    }

    private void resolveVertical(Entity entity) {
        int left = Math.floorDiv(entity.x, TILE_SIZE);
        int right = Math.floorDiv(entity.x + entity.width - 1, TILE_SIZE);

        if (entity.velocityY > 0) {
            int row = Math.floorDiv(entity.y + entity.height - 1, TILE_SIZE);
            if (anySolidInRow(row, left, right)) {
                entity.y = row * TILE_SIZE - entity.height;
                entity.velocityY = 0;
                entity.onGround = true;
            }
        } else if (entity.velocityY < 0) {
            int row = Math.floorDiv(entity.y, TILE_SIZE);
            if (anySolidInRow(row, left, right)) {
                entity.y = (row + 1) * TILE_SIZE;
                entity.velocityY = 0;
            }
        }
    }

    private boolean anySolidInColumn(int column, int topRow, int bottomRow) {
        for (int row = topRow; row <= bottomRow; row++) {
            if (tileManager.isSolid(column, row)) {
                return true;
            }
        }
        return false;
    }

    private boolean anySolidInRow(int row, int leftColumn, int rightColumn) {
        for (int column = leftColumn; column <= rightColumn; column++) {
            if (tileManager.isSolid(column, row)) {
                return true;
            }
        }
        return false;
    }
}
