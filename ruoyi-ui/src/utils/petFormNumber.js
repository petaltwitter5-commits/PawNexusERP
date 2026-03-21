export function isFiniteNumber(value) {
  if (value === undefined || value === null || value === "") {
    return false
  }
  const number = Number(value)
  return Number.isFinite(number)
}

export function normalizeNumber(value, fallback = 0) {
  return isFiniteNumber(value) ? Number(value) : fallback
}

export function normalizeFixedNumber(value, scale = 0, fallback = 0) {
  return Number(normalizeNumber(value, fallback).toFixed(scale))
}

export function hasNonNegativeNumber(value) {
  return isFiniteNumber(value) && Number(value) >= 0
}

export function hasPositiveNumber(value, min = 0) {
  return isFiniteNumber(value) && Number(value) > min
}

export function hasPositiveInteger(value) {
  return isFiniteNumber(value) && Number.isInteger(Number(value)) && Number(value) > 0
}

export function hasNonNegativeInteger(value) {
  return isFiniteNumber(value) && Number.isInteger(Number(value)) && Number(value) >= 0
}

export function isScientificNotation(value) {
  if (value === undefined || value === null || value === "") {
    return false
  }
  return /e/i.test(String(value).trim())
}

export function getPositiveQuantityError(value, label = "数量", scale = 3) {
  if (!isFiniteNumber(value)) {
    return `${label}必须为数字，请直接输入普通数字，不支持科学计数法`
  }
  if (isScientificNotation(value)) {
    return `${label}格式不正确：不支持科学计数法，请直接输入普通数字，例如 1000 或 0.125`
  }
  const number = Number(value)
  if (number <= 0) {
    return `${label}必须大于0`
  }
  const minValue = Number((1 / Math.pow(10, scale)).toFixed(scale))
  if (number < minValue) {
    return `${label}过小：系统最多支持${scale}位小数，请输入不小于${minValue.toFixed(scale)}的普通数字`
  }
  return ""
}
